// FUN_140016be4 @ 140016be4

undefined2 * FUN_140016be4(longlong *param_1,undefined8 *param_2,undefined2 *param_3)

{
  ulonglong uVar1;
  undefined2 *puVar2;
  longlong lVar3;
  longlong lVar4;
  undefined8 *puVar5;
  ulonglong uVar6;
  undefined8 *puVar7;
  undefined8 *puVar8;
  ulonglong uVar9;
  undefined8 *puVar10;
  
  lVar3 = *param_1;
  lVar4 = param_1[1] - *param_1 >> 1;
  uVar9 = 0x7fffffffffffffff;
  if (lVar4 == 0x7fffffffffffffff) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dd0();
  }
  uVar1 = lVar4 + 1;
  uVar6 = param_1[2] - *param_1 >> 1;
  if (0x7fffffffffffffff - (uVar6 >> 1) < uVar6) {
    uVar6 = 0xfffffffffffffffe;
  }
  else {
    uVar6 = (uVar6 >> 1) + uVar6;
    uVar9 = uVar1;
    if (uVar1 <= uVar6) {
      uVar9 = uVar6;
    }
    if (0x7fffffffffffffff < uVar9) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar6 = uVar9 * 2;
    if (uVar6 < 0x1000) {
      puVar5 = (undefined8 *)0x0;
      if (uVar6 != 0) {
        puVar5 = (undefined8 *)FUN_140026798(uVar6);
      }
      goto LAB_140016cb1;
    }
  }
  puVar5 = (undefined8 *)FUN_140001794(uVar6);
LAB_140016cb1:
  puVar2 = (undefined2 *)((longlong)puVar5 + ((longlong)param_2 - lVar3 >> 1) * 2);
  *puVar2 = *param_3;
  puVar8 = (undefined8 *)param_1[1];
  puVar7 = (undefined8 *)*param_1;
  puVar10 = puVar5;
  if (param_2 != puVar8) {
    FUN_140016bb4((undefined8 *)*param_1,(longlong)param_2,puVar5);
    puVar10 = (undefined8 *)(puVar2 + 1);
    puVar8 = (undefined8 *)param_1[1];
    puVar7 = param_2;
  }
  FUN_140016bb4(puVar7,(longlong)puVar8,puVar10);
  FUN_1400178c0(param_1,(longlong)puVar5,uVar1,uVar9);
  return puVar2;
}

