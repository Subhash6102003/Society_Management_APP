package com.societyapp.features.payment.presentation;

import com.societyapp.features.payment.domain.usecase.CreatePaymentSessionUseCase;
import com.societyapp.features.payment.domain.usecase.DownloadReceiptUseCase;
import com.societyapp.features.payment.domain.usecase.EmailReceiptUseCase;
import com.societyapp.features.payment.domain.usecase.GenerateReceiptUseCase;
import com.societyapp.features.payment.domain.usecase.GetAutoPayUseCase;
import com.societyapp.features.payment.domain.usecase.GetAvailablePaymentMethodsUseCase;
import com.societyapp.features.payment.domain.usecase.GetOverduePaymentsUseCase;
import com.societyapp.features.payment.domain.usecase.GetPendingPaymentsUseCase;
import com.societyapp.features.payment.domain.usecase.GetUserBillsUseCase;
import com.societyapp.features.payment.domain.usecase.GetUserPaymentsUseCase;
import com.societyapp.features.payment.domain.usecase.InitiatePaymentUseCase;
import com.societyapp.features.payment.domain.usecase.SetupAutoPayUseCase;
import com.societyapp.features.payment.domain.usecase.VerifyPaymentUseCase;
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
public final class PaymentViewModel_Factory implements Factory<PaymentViewModel> {
  private final Provider<GetUserPaymentsUseCase> getUserPaymentsUseCaseProvider;

  private final Provider<GetPendingPaymentsUseCase> getPendingPaymentsUseCaseProvider;

  private final Provider<GetOverduePaymentsUseCase> getOverduePaymentsUseCaseProvider;

  private final Provider<InitiatePaymentUseCase> initiatePaymentUseCaseProvider;

  private final Provider<VerifyPaymentUseCase> verifyPaymentUseCaseProvider;

  private final Provider<GetUserBillsUseCase> getUserBillsUseCaseProvider;

  private final Provider<GenerateReceiptUseCase> generateReceiptUseCaseProvider;

  private final Provider<GetAutoPayUseCase> getAutoPayUseCaseProvider;

  private final Provider<SetupAutoPayUseCase> setupAutoPayUseCaseProvider;

  private final Provider<GetAvailablePaymentMethodsUseCase> getAvailablePaymentMethodsUseCaseProvider;

  private final Provider<CreatePaymentSessionUseCase> createPaymentSessionUseCaseProvider;

  private final Provider<DownloadReceiptUseCase> downloadReceiptUseCaseProvider;

  private final Provider<EmailReceiptUseCase> emailReceiptUseCaseProvider;

  public PaymentViewModel_Factory(Provider<GetUserPaymentsUseCase> getUserPaymentsUseCaseProvider,
      Provider<GetPendingPaymentsUseCase> getPendingPaymentsUseCaseProvider,
      Provider<GetOverduePaymentsUseCase> getOverduePaymentsUseCaseProvider,
      Provider<InitiatePaymentUseCase> initiatePaymentUseCaseProvider,
      Provider<VerifyPaymentUseCase> verifyPaymentUseCaseProvider,
      Provider<GetUserBillsUseCase> getUserBillsUseCaseProvider,
      Provider<GenerateReceiptUseCase> generateReceiptUseCaseProvider,
      Provider<GetAutoPayUseCase> getAutoPayUseCaseProvider,
      Provider<SetupAutoPayUseCase> setupAutoPayUseCaseProvider,
      Provider<GetAvailablePaymentMethodsUseCase> getAvailablePaymentMethodsUseCaseProvider,
      Provider<CreatePaymentSessionUseCase> createPaymentSessionUseCaseProvider,
      Provider<DownloadReceiptUseCase> downloadReceiptUseCaseProvider,
      Provider<EmailReceiptUseCase> emailReceiptUseCaseProvider) {
    this.getUserPaymentsUseCaseProvider = getUserPaymentsUseCaseProvider;
    this.getPendingPaymentsUseCaseProvider = getPendingPaymentsUseCaseProvider;
    this.getOverduePaymentsUseCaseProvider = getOverduePaymentsUseCaseProvider;
    this.initiatePaymentUseCaseProvider = initiatePaymentUseCaseProvider;
    this.verifyPaymentUseCaseProvider = verifyPaymentUseCaseProvider;
    this.getUserBillsUseCaseProvider = getUserBillsUseCaseProvider;
    this.generateReceiptUseCaseProvider = generateReceiptUseCaseProvider;
    this.getAutoPayUseCaseProvider = getAutoPayUseCaseProvider;
    this.setupAutoPayUseCaseProvider = setupAutoPayUseCaseProvider;
    this.getAvailablePaymentMethodsUseCaseProvider = getAvailablePaymentMethodsUseCaseProvider;
    this.createPaymentSessionUseCaseProvider = createPaymentSessionUseCaseProvider;
    this.downloadReceiptUseCaseProvider = downloadReceiptUseCaseProvider;
    this.emailReceiptUseCaseProvider = emailReceiptUseCaseProvider;
  }

  @Override
  public PaymentViewModel get() {
    return newInstance(getUserPaymentsUseCaseProvider.get(), getPendingPaymentsUseCaseProvider.get(), getOverduePaymentsUseCaseProvider.get(), initiatePaymentUseCaseProvider.get(), verifyPaymentUseCaseProvider.get(), getUserBillsUseCaseProvider.get(), generateReceiptUseCaseProvider.get(), getAutoPayUseCaseProvider.get(), setupAutoPayUseCaseProvider.get(), getAvailablePaymentMethodsUseCaseProvider.get(), createPaymentSessionUseCaseProvider.get(), downloadReceiptUseCaseProvider.get(), emailReceiptUseCaseProvider.get());
  }

  public static PaymentViewModel_Factory create(
      Provider<GetUserPaymentsUseCase> getUserPaymentsUseCaseProvider,
      Provider<GetPendingPaymentsUseCase> getPendingPaymentsUseCaseProvider,
      Provider<GetOverduePaymentsUseCase> getOverduePaymentsUseCaseProvider,
      Provider<InitiatePaymentUseCase> initiatePaymentUseCaseProvider,
      Provider<VerifyPaymentUseCase> verifyPaymentUseCaseProvider,
      Provider<GetUserBillsUseCase> getUserBillsUseCaseProvider,
      Provider<GenerateReceiptUseCase> generateReceiptUseCaseProvider,
      Provider<GetAutoPayUseCase> getAutoPayUseCaseProvider,
      Provider<SetupAutoPayUseCase> setupAutoPayUseCaseProvider,
      Provider<GetAvailablePaymentMethodsUseCase> getAvailablePaymentMethodsUseCaseProvider,
      Provider<CreatePaymentSessionUseCase> createPaymentSessionUseCaseProvider,
      Provider<DownloadReceiptUseCase> downloadReceiptUseCaseProvider,
      Provider<EmailReceiptUseCase> emailReceiptUseCaseProvider) {
    return new PaymentViewModel_Factory(getUserPaymentsUseCaseProvider, getPendingPaymentsUseCaseProvider, getOverduePaymentsUseCaseProvider, initiatePaymentUseCaseProvider, verifyPaymentUseCaseProvider, getUserBillsUseCaseProvider, generateReceiptUseCaseProvider, getAutoPayUseCaseProvider, setupAutoPayUseCaseProvider, getAvailablePaymentMethodsUseCaseProvider, createPaymentSessionUseCaseProvider, downloadReceiptUseCaseProvider, emailReceiptUseCaseProvider);
  }

  public static PaymentViewModel newInstance(GetUserPaymentsUseCase getUserPaymentsUseCase,
      GetPendingPaymentsUseCase getPendingPaymentsUseCase,
      GetOverduePaymentsUseCase getOverduePaymentsUseCase,
      InitiatePaymentUseCase initiatePaymentUseCase, VerifyPaymentUseCase verifyPaymentUseCase,
      GetUserBillsUseCase getUserBillsUseCase, GenerateReceiptUseCase generateReceiptUseCase,
      GetAutoPayUseCase getAutoPayUseCase, SetupAutoPayUseCase setupAutoPayUseCase,
      GetAvailablePaymentMethodsUseCase getAvailablePaymentMethodsUseCase,
      CreatePaymentSessionUseCase createPaymentSessionUseCase,
      DownloadReceiptUseCase downloadReceiptUseCase, EmailReceiptUseCase emailReceiptUseCase) {
    return new PaymentViewModel(getUserPaymentsUseCase, getPendingPaymentsUseCase, getOverduePaymentsUseCase, initiatePaymentUseCase, verifyPaymentUseCase, getUserBillsUseCase, generateReceiptUseCase, getAutoPayUseCase, setupAutoPayUseCase, getAvailablePaymentMethodsUseCase, createPaymentSessionUseCase, downloadReceiptUseCase, emailReceiptUseCase);
  }
}
