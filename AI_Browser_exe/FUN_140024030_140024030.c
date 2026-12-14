// FUN_140024030 @ 140024030

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined1 FUN_140024030(undefined8 *param_1,short *param_2,int param_3)

{
  ushort *puVar1;
  ushort *puVar2;
  ushort *puVar3;
  short *psVar4;
  longlong lVar5;
  undefined1 uVar6;
  ushort *puVar7;
  longlong lVar8;
  undefined8 *puVar9;
  undefined1 auStack_78 [32];
  ushort local_58 [16];
  ushort local_38 [16];
  ulonglong local_18;
  
  local_18 = DAT_140071348 ^ (ulonglong)auStack_78;
  uVar6 = 1;
  if (param_3 == 1) {
    puVar1 = FUN_1400247c8(local_38,(undefined8 *)param_2);
    puVar2 = FUN_1400247c8(local_58,param_1);
    puVar3 = puVar1;
    if (7 < *(ulonglong *)(puVar1 + 0xc)) {
      puVar3 = *(ushort **)puVar1;
    }
    puVar7 = puVar2;
    if (7 < *(ulonglong *)(puVar2 + 0xc)) {
      puVar7 = *(ushort **)puVar2;
    }
    lVar5 = *(longlong *)(puVar2 + 8);
    if (lVar5 == *(longlong *)(puVar1 + 8)) {
      uVar6 = 1;
      if (lVar5 != 0) {
        lVar8 = (longlong)puVar7 - (longlong)puVar3;
        do {
          if (*(ushort *)(lVar8 + (longlong)puVar3) != *puVar3) goto LAB_1400240b6;
          puVar3 = puVar3 + 1;
          lVar5 = lVar5 + -1;
        } while (lVar5 != 0);
      }
    }
    else {
LAB_1400240b6:
      uVar6 = 0;
    }
    FID_conflict__Tidy_deallocate((longlong *)local_58);
    FID_conflict__Tidy_deallocate((longlong *)local_38);
  }
  else {
    psVar4 = param_2;
    if (7 < *(ulonglong *)(param_2 + 0xc)) {
      psVar4 = *(short **)param_2;
    }
    puVar9 = param_1;
    if (7 < (ulonglong)param_1[3]) {
      puVar9 = (undefined8 *)*param_1;
    }
    lVar5 = param_1[2];
    if (lVar5 == *(longlong *)(param_2 + 8)) {
      if (lVar5 != 0) {
        lVar8 = (longlong)puVar9 - (longlong)psVar4;
        do {
          if (*(short *)(lVar8 + (longlong)psVar4) != *psVar4) goto LAB_140024110;
          psVar4 = psVar4 + 1;
          lVar5 = lVar5 + -1;
        } while (lVar5 != 0);
      }
    }
    else {
LAB_140024110:
      uVar6 = 0;
    }
  }
  return uVar6;
}

