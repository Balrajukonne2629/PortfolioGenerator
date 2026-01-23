

# ✅ NEW (Use this one!):
FROM tomcat:10.1-jdk17-temurin

# The rest stays the same...
RUN rm -rf /usr/local/tomcat/webapps/*
COPY ROOT.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
CMD ["catalina.sh", "run"]