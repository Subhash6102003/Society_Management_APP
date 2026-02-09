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
public final class GetSocietyPaymentStatsUseCase_Factory implements Factory<GetSocietyPaymentStatsUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public GetSocietyPaymentStatsUseCase_Factory(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public GetSocietyPaymentStatsUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static GetSocietyPaymentStatsUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new GetSocietyPaymentStatsUseCase_Factory(paymentRepositoryProvider);
  }

  public static GetSocietyPaymentStatsUseCase newInstance(PaymentRepository paymentRepository) {
    return new GetSocietyPaymentStatsUseCase(paymentRepository);
  }
}
