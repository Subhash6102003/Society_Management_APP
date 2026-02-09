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
public final class EmailReceiptUseCase_Factory implements Factory<EmailReceiptUseCase> {
  private final Provider<PaymentRepository> paymentRepositoryProvider;

  public EmailReceiptUseCase_Factory(Provider<PaymentRepository> paymentRepositoryProvider) {
    this.paymentRepositoryProvider = paymentRepositoryProvider;
  }

  @Override
  public EmailReceiptUseCase get() {
    return newInstance(paymentRepositoryProvider.get());
  }

  public static EmailReceiptUseCase_Factory create(
      Provider<PaymentRepository> paymentRepositoryProvider) {
    return new EmailReceiptUseCase_Factory(paymentRepositoryProvider);
  }

  public static EmailReceiptUseCase newInstance(PaymentRepository paymentRepository) {
    return new EmailReceiptUseCase(paymentRepository);
  }
}
