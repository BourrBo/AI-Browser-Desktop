// FUN_14001cf30 @ 14001cf30

void FUN_14001cf30(longlong *param_1,ulonglong param_2)

{
  undefined8 *puVar1;
  ulonglong uVar2;
  ulonglong uVar3;
  longlong lVar4;
  
  if (0x7fffffffffffffff < param_2) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dd0();
  }
  lVar4 = param_1[1] - *param_1 >> 1;
  uVar2 = param_1[2] - *param_1 >> 1;
  if (0x7fffffffffffffff - (uVar2 >> 1) < uVar2) {
    uVar3 = 0x7fffffffffffffff;
    uVar2 = 0xfffffffffffffffe;
  }
  else {
    uVar2 = (uVar2 >> 1) + uVar2;
    uVar3 = param_2;
    if ((param_2 <= uVar2) && (uVar3 = uVar2, 0x7fffffffffffffff < uVar2)) {
                    /* WARNING: Subroutine does not return */
      FUN_140004bc4();
    }
    uVar2 = uVar3 * 2;
    if (uVar2 < 0x1000) {
      puVar1 = (undefined8 *)0x0;
      if (uVar2 != 0) {
        puVar1 = (undefined8 *)FUN_140026798(uVar2);
      }
      goto LAB_14001cfcf;
    }
  }
  puVar1 = (undefined8 *)FUN_140001794(uVar2);
LAB_14001cfcf:
  FUN_140028d10((undefined1 (*) [32])((longlong)puVar1 + lVar4 * 2),0,(param_2 - lVar4) * 2);
  FUN_140016bb4((undefined8 *)*param_1,param_1[1],puVar1);
  FUN_1400178c0(param_1,(longlong)puVar1,param_2,uVar3);
  return;
}

