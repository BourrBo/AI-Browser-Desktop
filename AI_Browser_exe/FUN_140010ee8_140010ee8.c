// FUN_140010ee8 @ 140010ee8

undefined ** FUN_140010ee8(undefined8 *param_1)

{
  ulonglong *puVar1;
  ulonglong uVar2;
  undefined **ppuVar3;
  ulonglong uVar4;
  undefined8 *puVar5;
  wchar_t *pwVar6;
  
  pwVar6 = L"Application";
  uVar2 = FUN_14002d22c((undefined1 (*) [32])L"Application");
  puVar5 = param_1;
  if (7 < (ulonglong)param_1[3]) {
    puVar5 = (undefined8 *)*param_1;
  }
  puVar1 = param_1 + 2;
  uVar4 = *puVar1;
  if (uVar4 == uVar2) {
    if (uVar4 != 0) {
      do {
        if (*(wchar_t *)((longlong)(puVar5 + -0x2800ab86) + (longlong)pwVar6) != *pwVar6)
        goto LAB_140010f49;
        pwVar6 = pwVar6 + 1;
        uVar4 = uVar4 - 1;
      } while (uVar4 != 0);
    }
    ppuVar3 = &PTR_u_Application_140071010;
  }
  else {
LAB_140010f49:
    pwVar6 = L"JavaOptions";
    uVar2 = FUN_14002d22c((undefined1 (*) [32])L"JavaOptions");
    puVar5 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      puVar5 = (undefined8 *)*param_1;
    }
    uVar4 = *puVar1;
    if (uVar4 == uVar2) {
      if (uVar4 != 0) {
        do {
          if (*(wchar_t *)((longlong)(puVar5 + -0x2800ab89) + (longlong)pwVar6) != *pwVar6)
          goto LAB_140010f94;
          pwVar6 = pwVar6 + 1;
          uVar4 = uVar4 - 1;
        } while (uVar4 != 0);
      }
      ppuVar3 = &PTR_u_JavaOptions_140071018;
    }
    else {
LAB_140010f94:
      pwVar6 = L"AppCDSJavaOptions";
      uVar2 = FUN_14002d22c((undefined1 (*) [32])L"AppCDSJavaOptions");
      puVar5 = param_1;
      if (7 < (ulonglong)param_1[3]) {
        puVar5 = (undefined8 *)*param_1;
      }
      uVar4 = *puVar1;
      if (uVar4 == uVar2) {
        if (uVar4 != 0) {
          do {
            if (*(wchar_t *)((longlong)(puVar5 + -0x2800ab8c) + (longlong)pwVar6) != *pwVar6)
            goto LAB_140010fdf;
            pwVar6 = pwVar6 + 1;
            uVar4 = uVar4 - 1;
          } while (uVar4 != 0);
        }
        ppuVar3 = &PTR_u_AppCDSJavaOptions_140071020;
      }
      else {
LAB_140010fdf:
        pwVar6 = L"AppCDSGenerateCacheJavaOptions";
        uVar2 = FUN_14002d22c((undefined1 (*) [32])L"AppCDSGenerateCacheJavaOptions");
        puVar5 = param_1;
        if (7 < (ulonglong)param_1[3]) {
          puVar5 = (undefined8 *)*param_1;
        }
        uVar4 = *puVar1;
        if (uVar4 == uVar2) {
          if (uVar4 != 0) {
            do {
              if (*(wchar_t *)((longlong)(puVar5 + -0x2800ab91) + (longlong)pwVar6) != *pwVar6)
              goto LAB_140011027;
              pwVar6 = pwVar6 + 1;
              uVar4 = uVar4 - 1;
            } while (uVar4 != 0);
          }
          ppuVar3 = &PTR_u_AppCDSGenerateCacheJavaOptions_140071028;
        }
        else {
LAB_140011027:
          pwVar6 = L"ArgOptions";
          uVar2 = FUN_14002d22c((undefined1 (*) [32])L"ArgOptions");
          if (7 < (ulonglong)param_1[3]) {
            param_1 = (undefined8 *)*param_1;
          }
          uVar4 = *puVar1;
          if (uVar4 == uVar2) {
            if (uVar4 != 0) {
              do {
                if (*(wchar_t *)((longlong)(param_1 + -0x2800ab99) + (longlong)pwVar6) != *pwVar6)
                goto LAB_14001106c;
                pwVar6 = pwVar6 + 1;
                uVar4 = uVar4 - 1;
              } while (uVar4 != 0);
            }
            ppuVar3 = &PTR_u_ArgOptions_140071030;
          }
          else {
LAB_14001106c:
            ppuVar3 = (undefined **)0x0;
          }
        }
      }
    }
  }
  return ppuVar3;
}

