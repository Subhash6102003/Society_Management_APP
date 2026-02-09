package com.societyapp.features.payment.domain.usecase;

import com.societyapp.features.payment.domain.repository.PaymentRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class GetUserReceiptsUseCase_Factory implements Factory<GetUserReceiptsUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public GetUserReceiptsUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public GetUserReceiptsUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static GetUserReceiptsUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new GetUserReceiptsUseCase_Factory(paymentRepositoryProvider);
  }

  public static GetUserReceiptsUseCase newInstance(PaymentRepository paymentRepository) {
    return new GetUserReceiptsUseCase(paymentRepository);
  }
}
