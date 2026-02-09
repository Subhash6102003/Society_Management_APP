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
public final class GetPaymentAnalyticsUseCase_Factory implements Factory<GetPaymentAnalyticsUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public GetPaymentAnalyticsUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public GetPaymentAnalyticsUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static GetPaymentAnalyticsUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new GetPaymentAnalyticsUseCase_Factory(paymentRepositoryProvider);
  }

  public static GetPaymentAnalyticsUseCase newInstance(PaymentRepository paymentRepository) {
    return new GetPaymentAnalyticsUseCase(paymentRepository);
  }
}
