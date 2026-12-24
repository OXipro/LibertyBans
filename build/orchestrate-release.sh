#!/bin/bash

#
# LibertyBans
# Copyright © 2026 Anand Beh
#
# LibertyBans is free software: you can redistribute it and/or modify
# it under the terms of the GNU Affero General Public License as
# published by the Free Software Foundation, either version 3 of the
# License, or (at your option) any later version.
#
# LibertyBans is distributed in the hope that it will be useful,
# but WITHOUT ANY WARRANTY; without even the implied warranty of
# MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
# GNU Affero General Public License for more details.
#
# You should have received a copy of the GNU Affero General Public License
# along with LibertyBans. If not, see <https://www.gnu.org/licenses/>
# and navigate to version 3 of the GNU Affero General Public License.
#

set -eo pipefail

if [ -z "$(git status --porcelain)" ]; then
    echo "Working directory is clean. Proceeding..."
else
    echo "Working directory must be clean (git) before releasing."
    exit 1
fi

if [ "$1" = "" ] || [ "$2" = "" ]
then
  echo "Usage: ./orchestrate-release.sh <release version> <next snapshot>. For example, if the current release is supposed to be 1.2.1, run build/orchestrate-release.sh 1.2.1 1.2.2-SNAPSHOT. This script requires commands git, mkdir, and mv."
  exit 1
fi

echo "Picked release number { $1 } and next snapshot { $2 }. Is this correct? (y/n)"
read answer
if [ "$answer" != "${answer#[Yy]}" ] ; then
  echo "Executing release..."
else
  echo "Aborting."
  exit 1
fi

PROG_NAME="orchestrate-release"
OUT_DIR="build/$PROG_NAME/$1"
MVN_OUT_DIR="$OUT_DIR/mvn-exec"
mkdir -p $MVN_OUT_DIR

./mvnw versions:set -DnewVersion=$1 > $MVN_OUT_DIR/1-versions-set
echo "Updated build file versions"

./mvnw clean verify -Pbuild-release,-docker-enabled,skip-all-tests > $MVN_OUT_DIR/2-prepare-and-verify
echo "Prepared release build"

echo "Moving logs to target/ and committing..."
mkdir -p target/$PROG_NAME
mv $OUT_DIR target/$PROG_NAME/$1
rm -R build/$PROG_NAME

# Add commit and tag
git add .
git commit -m "Release $1"
git tag -s -m "Release $1 (automatic tag via script)" $1

echo "Committed files. Deploying release..."
./mvnw clean deploy -Pbuild-release,-docker-enabled,skip-all-tests
echo "Release success. Must log-in to Maven Central's Sonatype website and publish the package."

./mvnw -q versions:set -DnewVersion=$2
git add .
git commit -m "Update to next snapshot version"
echo "Updated to and committed next snapshot version. Don't forget to release $1 on central."

