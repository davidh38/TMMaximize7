FROM clojure:tools-deps
WORKDIR /app
COPY deps.edn .
RUN clojure -P  
COPY src ./src
CMD ["clojure", "-X", "tm-maximize7.ui/run-ui"]