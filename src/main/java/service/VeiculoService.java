package service;

import dev.eduardo.veiculo.VeiculoRequest;
import dev.eduardo.veiculo.VeiculoResponse;
import dev.eduardo.veiculo.VeiculoServiceGrpc;
import io.grpc.stub.StreamObserver;

public class VeiculoService extends VeiculoServiceGrpc.VeiculoServiceImplBase {

    @Override
    public void consultarVeiculo(VeiculoRequest request, StreamObserver<VeiculoResponse> responseObserver) {
        var response = VeiculoResponse.newBuilder()
                .setPlaca(request.getPlaca())
                .setModelo("Gol")
                .setMarca("Volks")
                .setAno(2016)
                .setDisponivel(true)
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
