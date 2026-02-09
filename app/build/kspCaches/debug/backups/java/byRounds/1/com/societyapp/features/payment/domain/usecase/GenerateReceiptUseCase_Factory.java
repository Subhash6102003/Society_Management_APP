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
public final class GenerateReceiptUseCase_Factory implements Factory<GenerateReceiptUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public GenerateReceiptUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public GenerateReceiptUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static GenerateReceiptUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new GenerateReceiptUseCase_Factory(paymentRepositoryProvider);
  }

  public static GenerateReceiptUseCase newInstance(PaymentRepository paymentRepository) {
    return new GenerateReceiptUseCase(paymentRepository);
  }
}
