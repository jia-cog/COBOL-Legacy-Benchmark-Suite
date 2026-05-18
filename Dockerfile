FROM ubuntu:22.04

RUN apt-get update && \
    apt-get install -y --no-install-recommends gnucobol && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY . .

# Syntax-check all COBOL programs (runtime needs z/OS, DB2, CICS)
RUN mkdir -p /app/bin && \
    for f in src/programs/batch/*.cbl src/programs/common/*.cbl src/programs/online/*.cbl \
             src/programs/portfolio/*.cbl src/programs/test/*.cbl src/programs/utility/*.cbl; do \
      echo "Compiling $f..." && \
      cobc -fsyntax-only -I src/copybook "$f" || echo "WARN: $f had compilation issues"; \
    done

CMD ["echo", "COBOL Legacy Benchmark Suite - compilation-only container. Programs require z/OS runtime."]
