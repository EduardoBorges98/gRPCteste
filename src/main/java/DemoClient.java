import io.grpc.ManagedChannel;
import io.grpc.netty.shaded.io.grpc.netty.NettyChannelBuilder;
import dev.eduardo.veiculo.VeiculoServiceGrpc;
import dev.eduardo.veiculo.VeiculoRequest;
import dev.eduardo.veiculo.VeiculoResponse;

public class DemoClient {

    public static void main(String[] args) {
        ManagedChannel channel = NettyChannelBuilder.forAddress("localhost", 6565)
                .usePlaintext()
                .build();

        VeiculoServiceGrpc.VeiculoServiceBlockingStub stub = VeiculoServiceGrpc.newBlockingStub(channel);
        VeiculoRequest request = VeiculoRequest.newBuilder()
                .setPlaca("ABC-1234").build();

        VeiculoResponse response = stub.consultarVeiculo(request);
        System.out.println("Modelo: " + response.getModelo());

        channel.shutdown();

    }
}
