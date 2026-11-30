package org.jetbrains.kotlin.diagnostics

import com.intellij.psi.PsiElement

context(container: KtDiagnosticsContainer)
public fun warning0(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory0DelegateProvider = warning0<PsiElement>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun <A> warning1(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory1DelegateProvider<A> = warning1<PsiElement, _>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun <A, B> warning2(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory2DelegateProvider<A, B> = warning2<PsiElement, _, _>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun <A, B, C> warning3(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory3DelegateProvider<A, B, C> =
    warning3<PsiElement, _, _, _>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun <A, B, C, D> warning4(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory4DelegateProvider<A, B, C, D> =
    warning4<PsiElement, _, _, _, _>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun error0(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory0DelegateProvider = error0<PsiElement>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun <A> error1(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory1DelegateProvider<A> = error1<PsiElement, _>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun <A, B> error2(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory2DelegateProvider<A, B> = error2<PsiElement, _, _>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun <A, B, C> error3(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory3DelegateProvider<A, B, C> =
    error3<PsiElement, _, _, _>(positioningStrategyKind)

context(container: KtDiagnosticsContainer)
public fun <A, B, C, D> error4(
    positioningStrategyKind: PositioningStrategyKind = PositioningStrategyKinds.DEFAULT
): DiagnosticFactory4DelegateProvider<A, B, C, D> =
    error4<PsiElement, _, _, _, _>(positioningStrategyKind)

public fun DiagnosticFactory0DelegateProvider(
    severity: Severity,
    positioningStrategy: PositioningStrategyKind,
    container: KtDiagnosticsContainer,
): DiagnosticFactory0DelegateProvider =
    DiagnosticFactory0DelegateProvider(
        severity,
        positioningStrategy,
        PsiElement::class,
        container,
    )

public fun <A> DiagnosticFactory1DelegateProvider(
    severity: Severity,
    positioningStrategy: PositioningStrategyKind,
    container: KtDiagnosticsContainer,
): DiagnosticFactory1DelegateProvider<A> =
    DiagnosticFactory1DelegateProvider(
        severity,
        positioningStrategy,
        PsiElement::class,
        container,
    )

public fun <A, B> DiagnosticFactory2DelegateProvider(
    severity: Severity,
    positioningStrategy: PositioningStrategyKind,
    container: KtDiagnosticsContainer,
): DiagnosticFactory2DelegateProvider<A, B> =
    DiagnosticFactory2DelegateProvider(
        severity,
        positioningStrategy,
        PsiElement::class,
        container,
    )

public fun <A, B, C> DiagnosticFactory3DelegateProvider(
    severity: Severity,
    positioningStrategy: PositioningStrategyKind,
    container: KtDiagnosticsContainer,
): DiagnosticFactory3DelegateProvider<A, B, C> =
    DiagnosticFactory3DelegateProvider(
        severity,
        positioningStrategy,
        PsiElement::class,
        container,
    )

public fun <A, B, C, D> DiagnosticFactory4DelegateProvider(
    severity: Severity,
    positioningStrategy: PositioningStrategyKind,
    container: KtDiagnosticsContainer,
): DiagnosticFactory4DelegateProvider<A, B, C, D> =
    DiagnosticFactory4DelegateProvider(
        severity,
        positioningStrategy,
        PsiElement::class,
        container,
    )
