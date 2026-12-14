// FUN_140016af4 @ 140016af4

void FUN_140016af4(undefined8 *param_1,ulonglong param_2,undefined8 *param_3,longlong *param_4)

{
  undefined8 *puVar1;
  longlong lVar2;
  ulonglong uVar3;
  undefined8 *puVar4;
  undefined8 local_res8;
  
  if (param_2 != 0) {
    if (0x7fffffffffffffff < param_2) {
                    /* WARNING: Subroutine does not return */
      FUN_140004dd0();
    }
    uVar3 = param_2 * 2;
    if (uVar3 < 0x1000) {
      if (uVar3 == 0) {
        puVar4 = (undefined8 *)0x0;
      }
      else {
        puVar4 = (undefined8 *)FUN_140026798(uVar3);
      }
    }
    else {
      puVar4 = (undefined8 *)FUN_140001794(uVar3);
    }
    *param_1 = puVar4;
    param_1[1] = puVar4;
    param_1[2] = uVar3 + (longlong)puVar4;
    puVar1 = (undefined8 *)*param_3;
    lVar2 = *param_4;
    FUN_140016bb4(puVar1,lVar2,puVar4);
    local_res8 = 0;
    param_1[1] = (longlong)puVar4 + (lVar2 - (longlong)puVar1 >> 1) * 2;
    FUN_1400175e8(&local_res8);
  }
  return;
}

