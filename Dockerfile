# Use Tomcat 10 (since you use Jakarta EE)
FROM tomcat:10.1-jdk17-temurin

# Clear existing default apps
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy your WAR file
COPY ROOT.war /usr/local/tomcat/webapps/ROOT.war

# ⭐ ADD THIS MAGIC LINE BELOW ⭐
# This disables the shutdown port (-1) so Render stops hitting it by mistake
RUN sed -i 's/port="8005"/port="-1"/g' /usr/local/tomcat/conf/server.xml

# Open port 8080
EXPOSE 8080

# Start the server
CMD ["catalina.sh", "run"]