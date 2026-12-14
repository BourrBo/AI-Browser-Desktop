// FUN_140001f24 @ 140001f24

undefined8 * FUN_140001f24(longlong *param_1,undefined8 *param_2,undefined8 *param_3)

{
  ulonglong uVar1;
  longlong lVar2;
  longlong lVar3;
  undefined8 *puVar4;
  ulonglong uVar5;
  undefined8 *puVar6;
  undefined8 *puVar7;
  ulonglong uVar8;
  undefined8 *puVar9;
  undefined8 *puVar10;
  
  lVar2 = *param_1;
  lVar3 = param_1[1] - *param_1 >> 5;
  uVar8 = 0x7ffffffffffffff;
  if (lVar3 == 0x7ffffffffffffff) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dd0();
  }
  uVar1 = lVar3 + 1;
  uVar5 = param_1[2] - *param_1 >> 5;
  if (0x7ffffffffffffff - (uVar5 >> 1) < uVar5) {
    uVar5 = 0xffffffffffffffe0;
  }
  else {
    uVar5 = (uVar5 >> 1) + uVar5;
    uVar8 = uVar1;
    if (uVar1 <= uVar5) {
      uVar8 = uVar5;
    }
    if (0x7ffffffffffffff < uVar8) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar5 = uVar8 << 5;
    if (uVar5 < 0x1000) {
      if (uVar5 == 0) {
        puVar4 = (undefined8 *)0x0;
      }
      else {
        puVar4 = (undefined8 *)FUN_140026798(uVar5);
      }
      goto LAB_140001ffc;
    }
  }
  puVar4 = (undefined8 *)FUN_140001794(uVar5);
LAB_140001ffc:
  puVar9 = (undefined8 *)(((longlong)param_2 - lVar2 & 0xffffffffffffffe0U) + (longlong)puVar4);
  *puVar9 = 0;
  puVar9[1] = 0;
  puVar9[2] = 0;
  puVar9[3] = 0;
  puVar6 = param_3;
  if (7 < (ulonglong)param_3[3]) {
    puVar6 = (undefined8 *)*param_3;
  }
  FUN_140001b00(puVar9,puVar6,param_3[2]);
  puVar7 = (undefined8 *)param_1[1];
  puVar6 = (undefined8 *)*param_1;
  puVar10 = puVar4;
  if (param_2 != puVar7) {
    FUN_140002b64(puVar6,param_2,puVar4);
    puVar7 = (undefined8 *)param_1[1];
    puVar6 = param_2;
    puVar10 = puVar9 + 4;
  }
  FUN_140002b64(puVar6,puVar7,puVar10);
  FUN_140004500(param_1,(longlong)puVar4,uVar1,uVar8);
  return puVar9;
}

