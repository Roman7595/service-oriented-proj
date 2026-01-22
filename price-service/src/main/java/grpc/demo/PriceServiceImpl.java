package grpc.demo;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.concurrent.TimeUnit;

@GrpcService
public class PriceServiceImpl extends PriceServiceGrpc.PriceServiceImplBase {

    @Override
    public void calculateTicketPrice(TicketPriceRequest request, StreamObserver<TicketPriceResponse> responseObserver) {
        int score = (int) (Math.random() * 1000);

        try {
            TimeUnit.MILLISECONDS.sleep((long) (Math.random()*1000));
            score += request.getDepartureLocation().chars().map(
                    i ->
                           i%2==0 ? i : -i
            ).sum();
            score += request.getDestinationLocation().chars().map(
                    i ->
                            i%2==0 ? -i : i
            ).sum();

        } catch (InterruptedException e) {
            System.out.println("Cant wait");
        }


        TicketPriceResponse response = TicketPriceResponse.newBuilder()
                .setUserId(request.getUserId())
                .setPrice(score)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
        System.out.println(score);
    }
}
