// FUN_14001a744 @ 14001a744

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong FUN_14001a744(longlong param_1,longlong *param_2)

{
  byte bVar1;
  bool bVar2;
  ulonglong *puVar3;
  ulonglong uVar4;
  undefined8 *puVar5;
  ulonglong uVar6;
  longlong *plVar7;
  undefined8 *puVar8;
  int *piVar9;
  undefined *puVar10;
  ulonglong *puVar11;
  undefined8 *puVar12;
  undefined8 ****ppppuVar13;
  longlong *plVar14;
  undefined8 *puVar15;
  ulonglong uVar16;
  undefined1 auStackY_1c8 [32];
  longlong local_170 [17];
  undefined **local_e8 [12];
  undefined8 ***local_88;
  undefined8 uStack_80;
  ulonglong local_78;
  ulonglong local_70;
  longlong local_68 [4];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_1c8;
  puVar3 = (ulonglong *)FUN_140010ae0(param_2,&PTR_u_Application_140071010);
  FUN_140002234((longlong *)puVar3,&local_88,&PTR_u_app_modulepath_140071060);
  uVar4 = local_78;
  if (((*(char *)(local_78 + 0x19) == '\0') &&
      (bVar1 = FUN_140003f74(&PTR_u_app_modulepath_140071060,(undefined8 *)(local_78 + 0x20)),
      bVar1 == 0)) && (uVar4 != *puVar3)) {
    puVar12 = *(undefined8 **)(uVar4 + 0x28);
    puVar8 = *(undefined8 **)(uVar4 + 0x30);
    if (puVar12 != puVar8) {
      do {
        local_88 = (undefined8 ****)0x0;
        uStack_80 = 0;
        local_78 = 0;
        local_70 = 0;
        uVar4 = FUN_14002d22c((undefined1 (*) [32])L"--module-path");
        FUN_140001934(&local_88,(undefined8 *)L"--module-path",uVar4);
        uVar4 = local_78;
        puVar15 = *(undefined8 **)(param_1 + 0x28);
        if (puVar15 == *(undefined8 **)(param_1 + 0x30)) {
          FUN_140001f24((longlong *)(param_1 + 0x20),puVar15,&local_88);
        }
        else {
          *puVar15 = 0;
          puVar15[1] = 0;
          puVar15[2] = 0;
          puVar11 = puVar15 + 3;
          *puVar11 = 0;
          ppppuVar13 = &local_88;
          if (7 < local_70) {
            ppppuVar13 = (undefined8 ****)local_88;
          }
          if (0x7ffffffffffffffe < local_78) {
                    /* WARNING: Subroutine does not return */
            FUN_140004dbc();
          }
          if (local_78 < 8) {
            uVar16 = 0x10;
            uVar6 = 7;
            puVar5 = puVar15;
          }
          else {
            *puVar11 = 7;
            uVar6 = local_78 | 7;
            if (uVar6 < 0x7fffffffffffffff) {
              if (uVar6 < 10) {
                uVar6 = 10;
              }
              if (0x7fffffffffffffff < uVar6 + 1) {
                    /* WARNING: Subroutine does not return */
                FUN_140004bc4();
              }
              uVar16 = (uVar6 + 1) * 2;
              if (0xfff < uVar16) goto LAB_14001a8e2;
              if (uVar16 == 0) {
                puVar5 = (undefined8 *)0x0;
              }
              else {
                puVar5 = (undefined8 *)FUN_140026798(uVar16);
              }
            }
            else {
              uVar6 = 0x7ffffffffffffffe;
              uVar16 = 0xfffffffffffffffe;
LAB_14001a8e2:
              puVar5 = (undefined8 *)FUN_140001794(uVar16);
            }
            *puVar15 = puVar5;
            uVar16 = uVar4 * 2 + 2;
          }
          puVar15[2] = uVar4;
          *puVar11 = uVar6;
          FUN_140027850(puVar5,ppppuVar13,uVar16);
          *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
        }
        if (7 < local_70) {
          ppppuVar13 = (undefined8 ****)local_88;
          if ((0xfff < local_70 * 2 + 2) &&
             (ppppuVar13 = (undefined8 ****)local_88[-1],
             0x1f < (ulonglong)((longlong)local_88 + (-8 - (longlong)ppppuVar13)))) {
                    /* WARNING: Subroutine does not return */
            FUN_14002d050();
          }
          thunk_FUN_14002d0c8(ppppuVar13);
        }
        puVar15 = *(undefined8 **)(param_1 + 0x28);
        if (puVar15 == *(undefined8 **)(param_1 + 0x30)) {
          FUN_140001f24((longlong *)(param_1 + 0x20),puVar15,puVar12);
        }
        else {
          *puVar15 = 0;
          puVar15[1] = 0;
          puVar15[2] = 0;
          puVar15[3] = 0;
          puVar5 = puVar12;
          if (7 < (ulonglong)puVar12[3]) {
            puVar5 = (undefined8 *)*puVar12;
          }
          FUN_140001b00(puVar15,puVar5,puVar12[2]);
          *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
        }
        puVar12 = puVar12 + 4;
      } while (puVar12 != puVar8);
    }
  }
  FUN_140002234((longlong *)puVar3,&local_88,&PTR_u_app_classpath_140071058);
  uVar4 = local_78;
  if ((*(char *)(local_78 + 0x19) != '\0') ||
     (bVar1 = FUN_140003f74(&PTR_u_app_classpath_140071058,(undefined8 *)(local_78 + 0x20)),
     bVar1 != 0)) {
    uVar4 = *puVar3;
  }
  if (uVar4 != *puVar3) {
    local_88 = (undefined8 ****)0x0;
    uStack_80 = 0;
    local_78 = 0;
    local_70 = 0;
    uVar6 = FUN_14002d22c((undefined1 (*) [32])L"-classpath");
    FUN_140001934(&local_88,(undefined8 *)L"-classpath",uVar6);
    puVar12 = *(undefined8 **)(param_1 + 0x28);
    if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
      FUN_140001f24((longlong *)(param_1 + 0x20),puVar12,&local_88);
    }
    else {
      *puVar12 = 0;
      puVar12[1] = 0;
      puVar12[2] = 0;
      puVar12[3] = 0;
      ppppuVar13 = &local_88;
      if (7 < local_70) {
        ppppuVar13 = (undefined8 ****)local_88;
      }
      FUN_140001b00(puVar12,ppppuVar13,local_78);
      *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
    }
    FID_conflict__Tidy_deallocate((longlong *)&local_88);
    plVar7 = FUN_14000ec04((longlong *)&local_88,uVar4 + 0x20);
    puVar12 = *(undefined8 **)(param_1 + 0x28);
    if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
      FUN_140001f24((longlong *)(param_1 + 0x20),puVar12,plVar7);
    }
    else {
      *puVar12 = 0;
      puVar12[1] = 0;
      puVar12[2] = 0;
      puVar12[3] = 0;
      plVar14 = plVar7;
      if (7 < (ulonglong)plVar7[3]) {
        plVar14 = (longlong *)*plVar7;
      }
      FUN_140001b00(puVar12,plVar14,plVar7[2]);
      *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
    }
    FID_conflict__Tidy_deallocate((longlong *)&local_88);
  }
  FUN_140002234((longlong *)puVar3,&local_88,&PTR_u_app_splash_140071070);
  uVar4 = local_78;
  if ((*(char *)(local_78 + 0x19) != '\0') ||
     (bVar1 = FUN_140003f74(&PTR_u_app_splash_140071070,(undefined8 *)(local_78 + 0x20)), bVar1 != 0
     )) {
    uVar4 = *puVar3;
  }
  if (uVar4 != *puVar3) {
    FUN_14000ec28(&local_88,uVar4 + 0x20);
    bVar2 = FUN_14001f300((LPCWSTR)&local_88);
    if (bVar2) {
      puVar8 = FUN_140019354(local_68,(undefined1 (*) [32])L"-splash:",&local_88);
      puVar12 = *(undefined8 **)(param_1 + 0x28);
      if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
        FUN_140001f24((longlong *)(param_1 + 0x20),puVar12,puVar8);
      }
      else {
        *puVar12 = 0;
        puVar12[1] = 0;
        puVar12[2] = 0;
        puVar12[3] = 0;
        puVar15 = puVar8;
        if (7 < (ulonglong)puVar8[3]) {
          puVar15 = (undefined8 *)*puVar8;
        }
        FUN_140001b00(puVar12,puVar15,puVar8[2]);
        *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
      }
      FID_conflict__Tidy_deallocate(local_68);
    }
    else {
      piVar9 = (int *)FUN_14001c8bc();
      bVar2 = FUN_14001c930(piVar9,2);
      if (bVar2) {
        FUN_140002e14(local_170,1);
        FUN_1400012f0(local_170,"Splash property ignored. File \"");
        ppppuVar13 = &local_88;
        if (7 < local_70) {
          ppppuVar13 = (undefined8 ****)local_88;
        }
        FUN_14000230c(local_170,ppppuVar13,local_78);
        FUN_1400012f0(local_170,"\" not found");
        puVar10 = FUN_14001c8bc();
        FUN_140006fb4((longlong)puVar10,2,
                      (undefined1 (*) [32])
                      L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\JvmLauncher.cpp",
                      0x53,(undefined1 (*) [32])L"Jvm::initFromConfigFile",(longlong)local_170);
        FUN_140003a14((longlong)local_e8);
        local_e8[0] = std::ios_base::vftable;
        std::ios_base::_Ios_base_dtor((ios_base *)local_e8);
      }
    }
    FID_conflict__Tidy_deallocate((longlong *)&local_88);
  }
  puVar11 = (ulonglong *)FUN_140010ae0(param_2,&PTR_u_JavaOptions_140071018);
  FUN_140002234((longlong *)puVar11,&local_88,&PTR_u_java_options_140071088);
  uVar4 = local_78;
  if (((*(char *)(local_78 + 0x19) == '\0') &&
      (bVar1 = FUN_140003f74(&PTR_u_java_options_140071088,(undefined8 *)(local_78 + 0x20)),
      bVar1 == 0)) && (uVar4 != *puVar11)) {
    puVar8 = *(undefined8 **)(uVar4 + 0x30);
    for (puVar12 = *(undefined8 **)(uVar4 + 0x28); puVar12 != puVar8; puVar12 = puVar12 + 4) {
      puVar15 = *(undefined8 **)(param_1 + 0x28);
      if (puVar15 == *(undefined8 **)(param_1 + 0x30)) {
        FUN_140001f24((longlong *)(param_1 + 0x20),puVar15,puVar12);
      }
      else {
        *puVar15 = 0;
        puVar15[1] = 0;
        puVar15[2] = 0;
        puVar15[3] = 0;
        puVar5 = puVar12;
        if (7 < (ulonglong)puVar12[3]) {
          puVar5 = (undefined8 *)*puVar12;
        }
        FUN_140001b00(puVar15,puVar5,puVar12[2]);
        *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
      }
    }
  }
  puVar12 = FUN_140023378(&local_88);
  puVar8 = FUN_14001948c(local_68,(undefined1 (*) [32])L"-Djpackage.app-path=",puVar12);
  plVar7 = (longlong *)(param_1 + 0x20);
  puVar12 = *(undefined8 **)(param_1 + 0x28);
  if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
    FUN_140001f24(plVar7,puVar12,puVar8);
  }
  else {
    *puVar12 = 0;
    puVar12[1] = 0;
    puVar12[2] = 0;
    puVar12[3] = 0;
    puVar15 = puVar8;
    if (7 < (ulonglong)puVar8[3]) {
      puVar15 = (undefined8 *)*puVar8;
    }
    FUN_140001b00(puVar12,puVar15,puVar8[2]);
    *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
  }
  FID_conflict__Tidy_deallocate(local_68);
  FID_conflict__Tidy_deallocate((longlong *)&local_88);
  FUN_140002234((longlong *)puVar3,&local_88,&PTR_u_app_mainmodule_140071048);
  uVar4 = local_78;
  if ((*(char *)(local_78 + 0x19) != '\0') ||
     (bVar1 = FUN_140003f74(&PTR_u_app_mainmodule_140071048,(undefined8 *)(local_78 + 0x20)),
     bVar1 != 0)) {
    uVar4 = *puVar3;
  }
  if (uVar4 != *puVar3) {
    local_88 = (undefined8 ****)0x0;
    uStack_80 = 0;
    local_78 = 0;
    local_70 = 0;
    uVar6 = FUN_14002d22c((undefined1 (*) [32])&DAT_140056bd4);
    FUN_140001934(&local_88,(undefined8 *)&DAT_140056bd4,uVar6);
    puVar12 = *(undefined8 **)(param_1 + 0x28);
    if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
      FUN_140001f24(plVar7,puVar12,&local_88);
    }
    else {
      *puVar12 = 0;
      puVar12[1] = 0;
      puVar12[2] = 0;
      puVar12[3] = 0;
      ppppuVar13 = &local_88;
      if (7 < local_70) {
        ppppuVar13 = (undefined8 ****)local_88;
      }
      FUN_140001b00(puVar12,ppppuVar13,local_78);
      *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
    }
    FID_conflict__Tidy_deallocate((longlong *)&local_88);
    puVar8 = FUN_14000ec28(local_68,uVar4 + 0x20);
    puVar12 = *(undefined8 **)(param_1 + 0x28);
    if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
      FUN_140001f24(plVar7,puVar12,puVar8);
    }
    else {
      *puVar12 = 0;
      puVar12[1] = 0;
      puVar12[2] = 0;
      puVar12[3] = 0;
      puVar15 = puVar8;
      if (7 < (ulonglong)puVar8[3]) {
        puVar15 = (undefined8 *)*puVar8;
      }
      FUN_140001b00(puVar12,puVar15,puVar8[2]);
      *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
    }
    FID_conflict__Tidy_deallocate(local_68);
  }
  FUN_140002234((longlong *)puVar3,&local_88,&PTR_u_app_mainclass_140071050);
  uVar4 = local_78;
  if ((*(char *)(local_78 + 0x19) != '\0') ||
     (bVar1 = FUN_140003f74(&PTR_u_app_mainclass_140071050,(undefined8 *)(local_78 + 0x20)),
     bVar1 != 0)) {
    uVar4 = *puVar3;
  }
  if (uVar4 != *puVar3) {
    puVar8 = FUN_14000ec28(local_68,uVar4 + 0x20);
    puVar12 = *(undefined8 **)(param_1 + 0x28);
    if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
      FUN_140001f24(plVar7,puVar12,puVar8);
    }
    else {
      *puVar12 = 0;
      puVar12[1] = 0;
      puVar12[2] = 0;
      puVar12[3] = 0;
      puVar15 = puVar8;
      if (7 < (ulonglong)puVar8[3]) {
        puVar15 = (undefined8 *)*puVar8;
      }
      FUN_140001b00(puVar12,puVar15,puVar8[2]);
      *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
    }
    FID_conflict__Tidy_deallocate(local_68);
  }
  FUN_140002234((longlong *)puVar3,&local_88,&PTR_u_app_mainjar_140071040);
  uVar4 = local_78;
  if ((*(char *)(local_78 + 0x19) != '\0') ||
     (bVar1 = FUN_140003f74(&PTR_u_app_mainjar_140071040,(undefined8 *)(local_78 + 0x20)),
     bVar1 != 0)) {
    uVar4 = *puVar3;
  }
  if (uVar4 != *puVar3) {
    local_88 = (undefined8 ****)0x0;
    uStack_80 = 0;
    local_78 = 0;
    local_70 = 0;
    uVar6 = FUN_14002d22c((undefined1 (*) [32])L"-jar");
    FUN_140001934(&local_88,(undefined8 *)L"-jar",uVar6);
    puVar12 = *(undefined8 **)(param_1 + 0x28);
    if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
      FUN_140001f24(plVar7,puVar12,&local_88);
    }
    else {
      *puVar12 = 0;
      puVar12[1] = 0;
      puVar12[2] = 0;
      puVar12[3] = 0;
      ppppuVar13 = &local_88;
      if (7 < local_70) {
        ppppuVar13 = (undefined8 ****)local_88;
      }
      FUN_140001b00(puVar12,ppppuVar13,local_78);
      *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
    }
    FID_conflict__Tidy_deallocate((longlong *)&local_88);
    puVar8 = FUN_14000ec28(local_68,uVar4 + 0x20);
    puVar12 = *(undefined8 **)(param_1 + 0x28);
    if (puVar12 == *(undefined8 **)(param_1 + 0x30)) {
      FUN_140001f24(plVar7,puVar12,puVar8);
    }
    else {
      *puVar12 = 0;
      puVar12[1] = 0;
      puVar12[2] = 0;
      puVar12[3] = 0;
      puVar15 = puVar8;
      if (7 < (ulonglong)puVar8[3]) {
        puVar15 = (undefined8 *)*puVar8;
      }
      FUN_140001b00(puVar12,puVar15,puVar8[2]);
      *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
    }
    FID_conflict__Tidy_deallocate(local_68);
  }
  puVar3 = (ulonglong *)FUN_140010ae0(param_2,&PTR_u_ArgOptions_140071030);
  FUN_140002234((longlong *)puVar3,&local_88,&PTR_u_arguments_140071080);
  uVar4 = local_78;
  if (((*(char *)(local_78 + 0x19) == '\0') &&
      (bVar1 = FUN_140003f74(&PTR_u_arguments_140071080,(undefined8 *)(local_78 + 0x20)), bVar1 == 0
      )) && (uVar4 != *puVar3)) {
    puVar12 = *(undefined8 **)(uVar4 + 0x30);
    for (puVar8 = *(undefined8 **)(uVar4 + 0x28); puVar8 != puVar12; puVar8 = puVar8 + 4) {
      puVar15 = *(undefined8 **)(param_1 + 0x28);
      if (puVar15 == *(undefined8 **)(param_1 + 0x30)) {
        FUN_140001f24(plVar7,puVar15,puVar8);
      }
      else {
        *puVar15 = 0;
        puVar15[1] = 0;
        puVar15[2] = 0;
        puVar15[3] = 0;
        puVar5 = puVar8;
        if (7 < (ulonglong)puVar8[3]) {
          puVar5 = (undefined8 *)*puVar8;
        }
        FUN_140001b00(puVar15,puVar5,puVar8[2]);
        *(longlong *)(param_1 + 0x28) = *(longlong *)(param_1 + 0x28) + 0x20;
      }
    }
  }
  return param_1;
}

