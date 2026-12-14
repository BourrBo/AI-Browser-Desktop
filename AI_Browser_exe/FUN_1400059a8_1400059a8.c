// FUN_1400059a8 @ 1400059a8

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

longlong * FUN_1400059a8(longlong *param_1,undefined8 param_2,undefined8 param_3,undefined8 param_4)

{
  undefined8 ***pppuVar1;
  undefined8 **ppuVar2;
  undefined8 **ppuVar3;
  undefined8 *puVar4;
  undefined8 *puVar5;
  bool bVar6;
  undefined8 ***pppuVar7;
  longlong *plVar8;
  longlong *plVar9;
  undefined8 *puVar10;
  longlong *plVar11;
  undefined8 *puVar12;
  undefined1 auStack_e8 [32];
  undefined8 **local_c8;
  undefined8 **local_c0;
  undefined8 **local_b8;
  undefined8 **local_b0;
  longlong *local_a8;
  undefined8 **local_a0;
  undefined8 uStack_98;
  undefined8 local_90;
  undefined8 uStack_88;
  longlong local_80 [4];
  longlong local_60 [4];
  longlong local_40 [4];
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStack_e8;
  FUN_140003238((longlong *)&local_c8);
  plVar8 = (longlong *)0x0;
  if ((longlong *)param_1[0x1e] == (longlong *)0x0) {
    pppuVar7 = FUN_1400050dc((longlong)param_1);
    if (&local_c8 != pppuVar7) {
      ppuVar2 = *pppuVar7;
      *pppuVar7 = local_c8;
      ppuVar3 = pppuVar7[1];
      pppuVar7[1] = local_c0;
      local_c8 = ppuVar2;
      local_c0 = ppuVar3;
    }
    pppuVar1 = pppuVar7 + 2;
    if (&local_b8 != pppuVar1) {
      ppuVar2 = *pppuVar1;
      *pppuVar1 = local_b8;
      ppuVar3 = pppuVar7[3];
      pppuVar7[3] = local_b0;
      local_b8 = ppuVar2;
      local_b0 = ppuVar3;
    }
    if (pppuVar7 != (undefined8 ***)0x0) {
      FUN_14000436c((longlong *)pppuVar7,1);
    }
  }
  else {
    FUN_140003e28((longlong *)&local_c8,(longlong *)param_1[0x1e],param_3,param_4);
  }
  if (*param_1 != param_1[1]) {
    FUN_1400120b0((longlong *)&local_c8,&PTR_u_ArgOptions_140071030,&PTR_u_arguments_140071080,
                  param_1);
  }
  local_a8 = (longlong *)FUN_140026798(0x68);
  if (local_a8 != (undefined8 *)0x0) {
    plVar8 = FUN_140019a84(local_a8);
  }
  local_a8 = plVar8;
  bVar6 = FUN_140006ccc((longlong)param_1);
  if (!bVar6) {
    uStack_98 = 0;
    local_90 = _DAT_140055c10;
    uStack_88 = _UNK_140055c18;
    local_a0 = (undefined8 **)0x0;
    plVar9 = FUN_140022dd4(local_80,&DAT_140059248,(LPCWSTR)(param_1 + 0xf),&local_a0);
    puVar10 = FUN_140001680(local_40,plVar9,(ulonglong)DAT_14005682c);
    puVar10 = FUN_14000160c(local_60,puVar10,param_1 + 0xb);
    FUN_140004de4((longlong)plVar8,param_1 + 0xf,puVar10);
    FID_conflict__Tidy_deallocate(local_60);
    FID_conflict__Tidy_deallocate(local_40);
    FID_conflict__Tidy_deallocate(local_80);
    FID_conflict__Tidy_deallocate((longlong *)&local_a0);
  }
  plVar9 = FUN_1400060b8(local_80,(longlong *)&local_c8,(undefined8 ****)(param_1 + 7),
                         param_1 + 0x17);
  if (plVar8 != plVar9) {
    plVar11 = plVar9;
    if (7 < (ulonglong)plVar9[3]) {
      plVar11 = (longlong *)*plVar9;
    }
    FID_conflict_assign(plVar8,plVar11,plVar9[2]);
  }
  plVar9 = param_1 + 3;
  puVar10 = (undefined8 *)plVar8[5];
  if (puVar10 == (undefined8 *)plVar8[6]) {
    FUN_140001f24(plVar8 + 4,puVar10,plVar9);
  }
  else {
    *puVar10 = 0;
    puVar10[1] = 0;
    puVar10[2] = 0;
    puVar10[3] = 0;
    if (7 < (ulonglong)param_1[6]) {
      plVar9 = (longlong *)*plVar9;
    }
    FUN_140001b00(puVar10,plVar9,param_1[5]);
    plVar8[5] = plVar8[5] + 0x20;
  }
  FID_conflict__Tidy_deallocate(local_80);
  if ((char)param_1[0x1d] == '\0') {
    FUN_14001a744((longlong)plVar8,(longlong *)&local_c8);
  }
  else {
    puVar4 = (undefined8 *)param_1[1];
    for (puVar10 = (undefined8 *)*param_1; puVar10 != puVar4; puVar10 = puVar10 + 4) {
      puVar5 = (undefined8 *)plVar8[5];
      if (puVar5 == (undefined8 *)plVar8[6]) {
        FUN_140001f24(plVar8 + 4,puVar5,puVar10);
      }
      else {
        *puVar5 = 0;
        puVar5[1] = 0;
        puVar5[2] = 0;
        puVar5[3] = 0;
        puVar12 = puVar10;
        if (7 < (ulonglong)puVar10[3]) {
          puVar12 = (undefined8 *)*puVar10;
        }
        FUN_140001b00(puVar5,puVar12,puVar10[2]);
        plVar8[5] = plVar8[5] + 0x20;
      }
    }
  }
  FUN_1400020b8(&local_b8,&local_b8,local_b8[1]);
  thunk_FUN_14002d0c8(local_b8);
  FUN_140002124(&local_c8,&local_c8,local_c8[1]);
  thunk_FUN_14002d0c8(local_c8);
  return plVar8;
}

