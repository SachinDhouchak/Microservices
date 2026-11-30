**ZOOKEEPER CASE:**



* zookeeper start command -> **.\\bin\\windows\\zookeeper-server-start.bat .\\config\\zookeeper.properties**



* kafka start command -> **.\\bin\\windows\\kafka-server-start.bat .\\config\\server.properties**





**--------------------------------------------------------------**

**KRAFT CASE:**



* &#x20;Generate a unique Cluster ID: **.\\bin\\windows\\kafka-storage.bat random-uuid**



* Format the storage directory with the generated Cluster ID2: **.\\bin\\windows\\kafka-storage.bat format -t lME\_RaB2THadQlIMO2y2TQ -c .\\config\\kraft\\server.properties**



* &#x20;Start Kafka server: **.\\bin\\windows\\kafka-server-start.bat .\\config\\kraft\\server.properties**  



* Create new topic:  **bin\\windows\\kafka-topics.bat --create --topic order-topic --bootstrap-server localhost:9092**



* Check all topics: **bin\\windows\\kafka-topics.bat --list --bootstrap-server localhost:9092**











