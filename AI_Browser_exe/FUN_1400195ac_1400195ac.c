// FUN_1400195ac @ 1400195ac

undefined8 * FUN_1400195ac(longlong *param_1,undefined8 *param_2,undefined8 *param_3)

{
  ulonglong uVar1;
  undefined8 *puVar2;
  longlong lVar3;
  longlong lVar4;
  undefined8 *puVar5;
  ulonglong uVar6;
  undefined8 *puVar7;
  undefined8 *puVar8;
  ulonglong uVar9;
  undefined8 *puVar10;
  
  lVar3 = *param_1;
  lVar4 = param_1[1] - *param_1 >> 5;
  uVar9 = 0x7ffffffffffffff;
  if (lVar4 == 0x7ffffffffffffff) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dd0();
  }
  uVar1 = lVar4 + 1;
  uVar6 = param_1[2] - *param_1 >> 5;
  if (0x7ffffffffffffff - (uVar6 >> 1) < uVar6) {
    uVar6 = 0xffffffffffffffe0;
  }
  else {
    uVar6 = (uVar6 >> 1) + uVar6;
    uVar9 = uVar1;
    if (uVar1 <= uVar6) {
      uVar9 = uVar6;
    }
    if (0x7ffffffffffffff < uVar9) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar6 = uVar9 << 5;
    if (uVar6 < 0x1000) {
      if (uVar6 == 0) {
        puVar5 = (undefined8 *)0x0;
      }
      else {
        puVar5 = (undefined8 *)FUN_140026798(uVar6);
      }
      goto LAB_14001967f;
    }
  }
  puVar5 = (undefined8 *)FUN_140001794(uVar6);
LAB_14001967f:
  puVar2 = (undefined8 *)(((longlong)param_2 - lVar3 & 0xffffffffffffffe0U) + (longlong)puVar5);
  *puVar2 = 0;
  puVar2[1] = 0;
  puVar2[2] = 0;
  puVar2[3] = 0;
  FUN_140027850(puVar2,param_3,0x20);
  param_3[2] = 0;
  param_3[3] = 0xf;
  *(undefined1 *)param_3 = 0;
  puVar8 = (undefined8 *)param_1[1];
  puVar7 = (undefined8 *)*param_1;
  puVar10 = puVar5;
  if (param_2 != puVar8) {
    FUN_1400198a8(puVar7,param_2,puVar5);
    puVar8 = (undefined8 *)param_1[1];
    puVar7 = param_2;
    puVar10 = puVar2 + 4;
  }
  FUN_1400198a8(puVar7,puVar8,puVar10);
  FUN_14001a3e4(param_1,(longlong)puVar5,uVar1,uVar9);
  return puVar2;
}

