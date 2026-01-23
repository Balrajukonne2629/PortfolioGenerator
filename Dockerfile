# ✅ USE THIS EXACT IMAGE (Tomcat 10 + Java 21)
FROM tomcat:10.1-jdk21

# Clear default apps
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy your WAR file
COPY ROOT.war /usr/local/tomcat/webapps/ROOT.war

# Disable the shutdown port to prevent Render health check errors
RUN sed -i 's/port="8005"/port="-1"/g' /usr/local/tomcat/conf/server.xml

# Open port 8080
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]