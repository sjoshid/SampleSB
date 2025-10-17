### Hazelcast testing
* Make sure a HZ cluster is running.

#### How to access service externally?
* I had to do port forwarding to achieve this easily. 
  * `kubectl port-forward service/samplesb-service 30080:80`