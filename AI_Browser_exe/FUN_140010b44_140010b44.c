// FUN_140010b44 @ 140010b44

undefined ** FUN_140010b44(undefined8 *param_1)

{
  ulonglong *puVar1;
  ulonglong uVar2;
  undefined **ppuVar3;
  ulonglong uVar4;
  undefined8 *puVar5;
  wchar_t *pwVar6;
  
  pwVar6 = L"app.version";
  uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.version");
  puVar5 = param_1;
  if (7 < (ulonglong)param_1[3]) {
    puVar5 = (undefined8 *)*param_1;
  }
  puVar1 = param_1 + 2;
  uVar4 = *puVar1;
  if (uVar4 == uVar2) {
    if (uVar4 != 0) {
      do {
        if (*(wchar_t *)((longlong)(puVar5 + -0x2800ab9c) + (longlong)pwVar6) != *pwVar6)
        goto LAB_140010ba5;
        pwVar6 = pwVar6 + 1;
        uVar4 = uVar4 - 1;
      } while (uVar4 != 0);
    }
    ppuVar3 = &PTR_u_app_version_140071038;
  }
  else {
LAB_140010ba5:
    pwVar6 = L"app.mainjar";
    uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.mainjar");
    puVar5 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      puVar5 = (undefined8 *)*param_1;
    }
    uVar4 = *puVar1;
    if (uVar4 == uVar2) {
      if (uVar4 != 0) {
        do {
          if (*(wchar_t *)((longlong)(puVar5 + -0x2800ab9f) + (longlong)pwVar6) != *pwVar6)
          goto LAB_140010bf0;
          pwVar6 = pwVar6 + 1;
          uVar4 = uVar4 - 1;
        } while (uVar4 != 0);
      }
      ppuVar3 = &PTR_u_app_mainjar_140071040;
    }
    else {
LAB_140010bf0:
      pwVar6 = L"app.mainmodule";
      uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.mainmodule");
      puVar5 = param_1;
      if (7 < (ulonglong)param_1[3]) {
        puVar5 = (undefined8 *)*param_1;
      }
      uVar4 = *puVar1;
      if (uVar4 == uVar2) {
        if (uVar4 != 0) {
          do {
            if (*(wchar_t *)((longlong)(puVar5 + -0x2800aba2) + (longlong)pwVar6) != *pwVar6)
            goto LAB_140010c3b;
            pwVar6 = pwVar6 + 1;
            uVar4 = uVar4 - 1;
          } while (uVar4 != 0);
        }
        ppuVar3 = &PTR_u_app_mainmodule_140071048;
      }
      else {
LAB_140010c3b:
        pwVar6 = L"app.mainclass";
        uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.mainclass");
        puVar5 = param_1;
        if (7 < (ulonglong)param_1[3]) {
          puVar5 = (undefined8 *)*param_1;
        }
        uVar4 = *puVar1;
        if (uVar4 == uVar2) {
          if (uVar4 != 0) {
            do {
              if (*(wchar_t *)((longlong)(puVar5 + -0x2800aba6) + (longlong)pwVar6) != *pwVar6)
              goto LAB_140010c86;
              pwVar6 = pwVar6 + 1;
              uVar4 = uVar4 - 1;
            } while (uVar4 != 0);
          }
          ppuVar3 = &PTR_u_app_mainclass_140071050;
        }
        else {
LAB_140010c86:
          pwVar6 = L"app.classpath";
          uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.classpath");
          puVar5 = param_1;
          if (7 < (ulonglong)param_1[3]) {
            puVar5 = (undefined8 *)*param_1;
          }
          uVar4 = *puVar1;
          if (uVar4 == uVar2) {
            if (uVar4 != 0) {
              do {
                if (*(wchar_t *)((longlong)(puVar5 + -0x2800abaa) + (longlong)pwVar6) != *pwVar6)
                goto LAB_140010cd1;
                pwVar6 = pwVar6 + 1;
                uVar4 = uVar4 - 1;
              } while (uVar4 != 0);
            }
            ppuVar3 = &PTR_u_app_classpath_140071058;
          }
          else {
LAB_140010cd1:
            pwVar6 = L"app.modulepath";
            uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.modulepath");
            puVar5 = param_1;
            if (7 < (ulonglong)param_1[3]) {
              puVar5 = (undefined8 *)*param_1;
            }
            uVar4 = *puVar1;
            if (uVar4 == uVar2) {
              if (uVar4 != 0) {
                do {
                  if (*(wchar_t *)((longlong)(puVar5 + -0x2800abae) + (longlong)pwVar6) != *pwVar6)
                  goto LAB_140010d1c;
                  pwVar6 = pwVar6 + 1;
                  uVar4 = uVar4 - 1;
                } while (uVar4 != 0);
              }
              ppuVar3 = &PTR_u_app_modulepath_140071060;
            }
            else {
LAB_140010d1c:
              pwVar6 = L"app.runtime";
              uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.runtime");
              puVar5 = param_1;
              if (7 < (ulonglong)param_1[3]) {
                puVar5 = (undefined8 *)*param_1;
              }
              uVar4 = *puVar1;
              if (uVar4 == uVar2) {
                if (uVar4 != 0) {
                  do {
                    if (*(wchar_t *)((longlong)(puVar5 + -0x2800abb2) + (longlong)pwVar6) != *pwVar6
                       ) goto LAB_140010d67;
                    pwVar6 = pwVar6 + 1;
                    uVar4 = uVar4 - 1;
                  } while (uVar4 != 0);
                }
                ppuVar3 = &PTR_u_app_runtime_140071068;
              }
              else {
LAB_140010d67:
                pwVar6 = L"app.splash";
                uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.splash");
                puVar5 = param_1;
                if (7 < (ulonglong)param_1[3]) {
                  puVar5 = (undefined8 *)*param_1;
                }
                uVar4 = *puVar1;
                if (uVar4 == uVar2) {
                  if (uVar4 != 0) {
                    do {
                      if (*(wchar_t *)((longlong)(puVar5 + -0x2800abb5) + (longlong)pwVar6) !=
                          *pwVar6) goto LAB_140010db2;
                      pwVar6 = pwVar6 + 1;
                      uVar4 = uVar4 - 1;
                    } while (uVar4 != 0);
                  }
                  ppuVar3 = &PTR_u_app_splash_140071070;
                }
                else {
LAB_140010db2:
                  pwVar6 = L"app.memory";
                  uVar2 = FUN_14002d22c((undefined1 (*) [32])L"app.memory");
                  puVar5 = param_1;
                  if (7 < (ulonglong)param_1[3]) {
                    puVar5 = (undefined8 *)*param_1;
                  }
                  uVar4 = *puVar1;
                  if (uVar4 == uVar2) {
                    if (uVar4 != 0) {
                      do {
                        if (*(wchar_t *)((longlong)(puVar5 + -0x2800abb8) + (longlong)pwVar6) !=
                            *pwVar6) goto LAB_140010dfd;
                        pwVar6 = pwVar6 + 1;
                        uVar4 = uVar4 - 1;
                      } while (uVar4 != 0);
                    }
                    ppuVar3 = &PTR_u_app_memory_140071078;
                  }
                  else {
LAB_140010dfd:
                    pwVar6 = L"arguments";
                    uVar2 = FUN_14002d22c((undefined1 (*) [32])L"arguments");
                    puVar5 = param_1;
                    if (7 < (ulonglong)param_1[3]) {
                      puVar5 = (undefined8 *)*param_1;
                    }
                    uVar4 = *puVar1;
                    if (uVar4 == uVar2) {
                      if (uVar4 != 0) {
                        do {
                          if (*(wchar_t *)((longlong)(puVar5 + -0x2800abbb) + (longlong)pwVar6) !=
                              *pwVar6) goto LAB_140010e48;
                          pwVar6 = pwVar6 + 1;
                          uVar4 = uVar4 - 1;
                        } while (uVar4 != 0);
                      }
                      ppuVar3 = &PTR_u_arguments_140071080;
                    }
                    else {
LAB_140010e48:
                      pwVar6 = L"java-options";
                      uVar2 = FUN_14002d22c((undefined1 (*) [32])L"java-options");
                      puVar5 = param_1;
                      if (7 < (ulonglong)param_1[3]) {
                        puVar5 = (undefined8 *)*param_1;
                      }
                      uVar4 = *puVar1;
                      if (uVar4 == uVar2) {
                        if (uVar4 != 0) {
                          do {
                            if (*(wchar_t *)((longlong)(puVar5 + -0x2800abbe) + (longlong)pwVar6) !=
                                *pwVar6) goto LAB_140010e90;
                            pwVar6 = pwVar6 + 1;
                            uVar4 = uVar4 - 1;
                          } while (uVar4 != 0);
                        }
                        ppuVar3 = &PTR_u_java_options_140071088;
                      }
                      else {
LAB_140010e90:
                        pwVar6 = L"win.norestart";
                        uVar2 = FUN_14002d22c((undefined1 (*) [32])L"win.norestart");
                        if (7 < (ulonglong)param_1[3]) {
                          param_1 = (undefined8 *)*param_1;
                        }
                        uVar4 = *puVar1;
                        if (uVar4 == uVar2) {
                          if (uVar4 != 0) {
                            do {
                              if (*(wchar_t *)((longlong)(param_1 + -0x2800abc2) + (longlong)pwVar6)
                                  != *pwVar6) goto LAB_140010ed5;
                              pwVar6 = pwVar6 + 1;
                              uVar4 = uVar4 - 1;
                            } while (uVar4 != 0);
                          }
                          ppuVar3 = &PTR_u_win_norestart_140071090;
                        }
                        else {
LAB_140010ed5:
                          ppuVar3 = (undefined **)0x0;
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
    }
  }
  return ppuVar3;
}

