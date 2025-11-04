# Usa uma imagem base Java com suporte a GraalVM (melhor performance/tamanho)
FROM eclipse-temurin:17-jdk-jammy as builder

# Define o diretório de trabalho
WORKDIR /app

# Copia os arquivos de configuração do Maven e o código-fonte
COPY pom.xml .
COPY src /app/src

# Constrói o projeto e cria o JAR executável
RUN ./mvnw clean package -DskipTests

# ----------------------------------------------------
# Imagem de Produção (menor e mais segura)
# ----------------------------------------------------
FROM eclipse-temurin:17-jre-jammy

# Define o diretório de trabalho
WORKDIR /app

# Copia o JAR do estágio de construção
COPY --from=builder /app/target/*.jar defesa-consumidor-api.jar

# Expõe a porta que a aplicação Spring Boot irá rodar
EXPOSE 8080

# Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "defesa-consumidor-api.jar"]
