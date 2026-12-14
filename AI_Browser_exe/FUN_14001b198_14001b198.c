// FUN_14001b198 @ 14001b198

ulonglong FUN_14001b198(undefined8 *param_1,undefined8 *param_2)

{
  longlong *plVar1;
  bool bVar2;
  int iVar3;
  longlong lVar4;
  int *piVar5;
  undefined *puVar6;
  longlong lVar7;
  undefined8 *puVar8;
  undefined8 *puVar9;
  longlong lVar10;
  ulonglong uVar11;
  longlong lVar12;
  longlong local_118 [17];
  undefined **local_90 [13];
  
  puVar9 = param_2 + 5;
  uVar11 = param_1[2] + 1;
  if (param_2 != (undefined8 *)0x0) {
    puVar8 = param_1;
    if (0xf < (ulonglong)param_1[3]) {
      puVar8 = (undefined8 *)*param_1;
    }
    FUN_140027850(puVar9,puVar8,uVar11);
    *param_2 = puVar9;
    param_2[2] = (longlong)puVar9 + uVar11;
    iVar3 = (int)((longlong)(param_1[5] - param_1[4]) >> 5);
    *(int *)(param_2 + 1) = iVar3;
    *(undefined8 *)((longlong)puVar9 + uVar11 + (longlong)iVar3 * 8) = 0;
  }
  lVar7 = param_1[4];
  lVar4 = param_1[5] - lVar7 >> 5;
  puVar9 = (undefined8 *)((longlong)puVar9 + lVar4 * 8 + uVar11 + 8);
  lVar10 = 0;
  if (param_2 != (undefined8 *)0x0) {
    lVar10 = param_2[2];
  }
  lVar12 = 0;
  if (lVar4 != 0) {
    lVar4 = 0;
    do {
      puVar8 = (undefined8 *)(lVar4 + lVar7);
      lVar7 = puVar8[2];
      if (param_2 != (undefined8 *)0x0) {
        if (0xf < (ulonglong)puVar8[3]) {
          puVar8 = (undefined8 *)*puVar8;
        }
        FUN_140027850(puVar9,puVar8,lVar7 + 1U);
        *(undefined8 **)(lVar10 + lVar12 * 8) = puVar9;
      }
      puVar9 = (undefined8 *)((longlong)puVar9 + lVar7 + 1U);
      lVar12 = lVar12 + 1;
      lVar4 = lVar4 + 0x20;
      lVar7 = param_1[4];
    } while (lVar12 != param_1[5] - lVar7 >> 5);
  }
  plVar1 = param_1 + 7;
  if (param_2 != (undefined8 *)0x0) {
    param_2[3] = puVar9;
    *(int *)((longlong)param_2 + 0xc) = (int)(param_1[8] - *plVar1 >> 5);
  }
  puVar9 = FUN_140019938(plVar1,(longlong)param_2,0x18,puVar9 + (param_1[8] - *plVar1 >> 5));
  if (param_2 != (undefined8 *)0x0) {
    param_2[4] = puVar9;
  }
  puVar9 = FUN_140019938(param_1 + 10,(longlong)param_2,0x20,
                         puVar9 + ((longlong)(param_1[0xb] - param_1[10]) >> 5));
  uVar11 = (longlong)puVar9 - (longlong)param_2;
  piVar5 = (int *)FUN_14001c8bc();
  bVar2 = FUN_14001c930(piVar5,0);
  if (param_2 == (undefined8 *)0x0) {
    if (bVar2) {
      FUN_140002e14(local_118,1);
      FUN_1400012f0(local_118,"Need ");
      FUN_14001a040(local_118,uVar11);
      FUN_1400012f0(local_118," bytes for JvmlLauncherData buffer");
      puVar6 = FUN_14001c8bc();
      FUN_140006fb4((longlong)puVar6,0,
                    (undefined1 (*) [32])
                    L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\JvmLauncher.cpp",0x139
                    ,(undefined1 (*) [32])
                     L"`anonymous-namespace\'::JliLaunchData::initJvmlLauncherData",
                    (longlong)local_118);
      FUN_140003a14((longlong)local_90);
      local_90[0] = std::ios_base::vftable;
      std::ios_base::_Ios_base_dtor((ios_base *)local_90);
    }
  }
  else if (bVar2) {
    FUN_140002e14(local_118,1);
    FUN_1400012f0(local_118,"Initialized ");
    FUN_14001a040(local_118,uVar11);
    FUN_1400012f0(local_118," bytes at ");
    FUN_140019e84(local_118,param_2);
    FUN_1400012f0(local_118," address");
    puVar6 = FUN_14001c8bc();
    FUN_140006fb4((longlong)puVar6,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\share\\native\\applauncher\\JvmLauncher.cpp",0x136,
                  (undefined1 (*) [32])
                  L"`anonymous-namespace\'::JliLaunchData::initJvmlLauncherData",(longlong)local_118
                 );
    FUN_140003a14((longlong)local_90);
    local_90[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_90);
  }
  return uVar11 & 0xffffffff;
}

