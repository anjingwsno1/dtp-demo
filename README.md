# dtp-demo
1. 启动单机模式Nacos：./startup.sh -m standalone，访问http://127.0.0.1:8848/nacos
2. docker run -d --name redis -p 6379:6379 redis
3. docker run -d \
  --name node-exporter \
  -p 9100:9100 \
  prom/node-exporter
访问 http://127.0.0.1:9100/metrics
4. docker run -d \
  --name prometheus \
  -p 9090:9090 \
  -v /Users/anjingwsno1/Downloads/prometheus.yml:/etc/prometheus/prometheus.yml \
  prom/prometheus
在../prometheus/路径下创建prometheus.yml文件
targets中指定的ip可以去Nacos上面
访问 http://localhost:9090/
5. docker run -d \
  --name grafana \
  -p 3000:3000 \
  grafana/grafana
访问 http://localhost:3000
添加数据源Configuration——>Data sources：
