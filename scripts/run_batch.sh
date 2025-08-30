#!/usr/bin/env bash
# usage: run_batch.sh /path/to/input.xml /path/to/output.json
INPUT=${1:-/data/input/input.xml}
OUTPUT=${2:-/data/output/result.json}
JAR_PATH=/opt/xml-to-json-batch/xml-to-json-batch.jar
LOG=/var/log/xml-batch/$(date +'%Y%m%d_%H%M%S').log

mkdir -p $(dirname "$LOG")
echo "Starting batch at $(date) input=$INPUT output=$OUTPUT" >> "$LOG"

java -jar "$JAR_PATH" "$INPUT" "$OUTPUT" >> "$LOG" 2>&1
RC=$?

if [ $RC -ne 0 ]; then
  echo "Job failed with code $RC" >> "$LOG"
  exit $RC
fi

echo "Job completed successfully at $(date)" >> "$LOG"
exit 0
