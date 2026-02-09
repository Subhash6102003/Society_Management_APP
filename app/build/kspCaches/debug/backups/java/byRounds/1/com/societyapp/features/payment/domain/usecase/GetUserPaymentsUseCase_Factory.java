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
public final class GetUserPaymentsUseCase_Factory implements Factory<GetUserPaymentsUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public GetUserPaymentsUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public GetUserPaymentsUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static GetUserPaymentsUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new GetUserPaymentsUseCase_Factory(paymentRepositoryProvider);
  }

  public static GetUserPaymentsUseCase newInstance(PaymentRepository paymentRepository) {
    return new GetUserPaymentsUseCase(paymentRepository);
  }
}
