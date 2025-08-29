.PHONY: build build-parking build-user build-gateway run-parking run-user run-gateway docker docker-parking docker-user docker-gateway push deploy

build:
	mvn -B -DskipTests package -f services/parking-service/pom.xml
	mvn -B -DskipTests package -f services/user-service/pom.xml
	mvn -B -DskipTests package -f services/gateway-service/pom.xml

build-parking:
	mvn -B -DskipTests package -f services/parking-service/pom.xml

build-user:
	mvn -B -DskipTests package -f services/user-service/pom.xml

build-gateway:
	mvn -B -DskipTests package -f services/gateway-service/pom.xml

run-parking:
	cd services/parking-service && mvn -DskipTests spring-boot:run

run-user:
	cd services/user-service && mvn -DskipTests spring-boot:run

run-gateway:
	cd services/gateway-service && mvn -DskipTests spring-boot:run

docker:
	@echo "Specify IMG and DIR, e.g., make docker IMG=user/service:tag DIR=services/parking-service"

docker-parking:
	docker build -t $(IMG) services/parking-service

docker-user:
	docker build -t $(IMG) services/user-service

docker-gateway:
	docker build -t $(IMG) services/gateway-service

push:
	docker push $(IMG)

deploy:
	kubectl apply -f k8s/manifests
