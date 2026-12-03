#!/bin/zsh -i
set -euo pipefail

first=${1:-1}
second=${2:-$first}

# Extract year and day from: "You are on year 26 day 3 level 1. Active profile: kt"
info=$(aoc -e)
year=$(echo "$info" | awk '{for(i=1;i<=NF;i++) if($i=="year") print $(i+1)}')
day=$(echo "$info" | awk '{for(i=1;i<=NF;i++) if($i=="day") print $(i+1)}')

if [[ -z "$year" || -z "$day" ]]; then
  echo "Could not parse year/day from: $info" >&2
  exit 1
fi

dir="y-$year/src/main/resources/d$day"
if [[ ! -d "$dir" ]]; then
  echo "Directory does not exist: $dir" >&2
  exit 1
fi

for ((i = first; i <= second; i++)); do
  touch "$dir/example-$i.txt"
  echo "Created $dir/example-$i.txt"
done
