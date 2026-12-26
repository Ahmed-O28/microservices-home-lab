Future Enhancements

Multiple microservices->
All the micro-services communicating between them->
implementing notification microservice
implementing load-balancer->
including kafka-message-queue


//customer service is communicating with fraud
customer needs to know in what are all the ports the fraud service is running

//every service register themselves in the eureke server then whenever the service needs to communicates with other service ask the eureka server to know where the service is running


register in the eureka server
service discovery request to eureka server
location of the service from eureka server
communation established(refer eureka_server.png)

add the spring.cloud-version dependency in pom.xml


//load-balancing algo's(refer .load-balancing-algo.img)

round-robin
least-connections
least-time
hashing and ip hash

//rabbit mq is a message queue
consist of a queue and stores full of messages
that can be retrieved by notification service