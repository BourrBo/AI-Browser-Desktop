// FUN_140016d18 @ 140016d18

void FUN_140016d18(longlong *param_1,longlong *param_2,undefined8 *param_3,ulonglong param_4)

{
  ulonglong uVar1;
  longlong *plVar2;
  undefined8 *puVar3;
  longlong *plVar4;
  longlong lVar5;
  ulonglong uVar6;
  ulonglong uVar7;
  undefined8 *puVar8;
  
  plVar4 = (longlong *)*param_1;
  plVar2 = (longlong *)param_1[1];
  puVar3 = (undefined8 *)0x0;
  if (param_4 == 0) {
    return;
  }
  if (param_4 <= (ulonglong)(param_1[2] - (longlong)plVar2 >> 5)) {
    if (param_4 < (ulonglong)((longlong)plVar2 - (longlong)param_2 >> 5)) {
      puVar3 = FUN_140002b64(plVar2 + param_4 * -4,plVar2,plVar2);
      param_1[1] = (longlong)puVar3;
      FUN_140016fc4(param_2,plVar2 + param_4 * -4,plVar2);
      for (plVar4 = param_2; plVar4 != param_2 + param_4 * 4; plVar4 = plVar4 + 4) {
        FID_conflict__Tidy_deallocate(plVar4);
      }
      FUN_140008c64(param_3,param_4,param_2);
      return;
    }
    puVar3 = FUN_140002b64(param_2,plVar2,param_2 + param_4 * 4);
    param_1[1] = (longlong)puVar3;
    for (plVar4 = param_2; plVar4 != plVar2; plVar4 = plVar4 + 4) {
      FID_conflict__Tidy_deallocate(plVar4);
    }
    FUN_140008c64(param_3,param_4,param_2);
    return;
  }
  lVar5 = (longlong)plVar2 - (longlong)plVar4 >> 5;
  uVar7 = 0x7ffffffffffffff;
  if (0x7ffffffffffffffU - lVar5 < param_4) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dd0();
  }
  uVar1 = lVar5 + param_4;
  uVar6 = param_1[2] - (longlong)plVar4 >> 5;
  if (0x7ffffffffffffff - (uVar6 >> 1) < uVar6) {
    uVar6 = 0xffffffffffffffe0;
  }
  else {
    uVar6 = (uVar6 >> 1) + uVar6;
    uVar7 = uVar1;
    if (uVar1 <= uVar6) {
      uVar7 = uVar6;
    }
    if (0x7ffffffffffffff < uVar7) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar6 = uVar7 << 5;
    if (uVar6 < 0x1000) {
      if (uVar6 != 0) {
        puVar3 = (undefined8 *)FUN_140026798(uVar6);
      }
      goto LAB_140016e37;
    }
  }
  puVar3 = (undefined8 *)FUN_140001794(uVar6);
LAB_140016e37:
  lVar5 = (longlong)param_2 - (longlong)plVar4 >> 5;
  FUN_140008c64(param_3,param_4,puVar3 + lVar5 * 4);
  if ((param_4 != 1) || (puVar8 = puVar3, param_2 != plVar2)) {
    FUN_140002b64(plVar4,param_2,puVar3);
    plVar4 = param_2;
    puVar8 = puVar3 + (lVar5 + param_4) * 4;
  }
  FUN_140002b64(plVar4,plVar2,puVar8);
  FUN_140004500(param_1,(longlong)puVar3,uVar1,uVar7);
  return;
}

