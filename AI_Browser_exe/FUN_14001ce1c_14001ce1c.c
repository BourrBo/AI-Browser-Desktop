// FUN_14001ce1c @ 14001ce1c

void FUN_14001ce1c(undefined8 *param_1,ulonglong param_2)

{
  ulonglong uVar1;
  undefined1 (*pauVar2) [32];
  undefined8 local_res8;
  
  if (param_2 != 0) {
    if (0x7fffffffffffffff < param_2) {
                    /* WARNING: Subroutine does not return */
      FUN_140004dd0();
    }
    uVar1 = param_2 * 2;
    if (uVar1 < 0x1000) {
      if (uVar1 == 0) {
        pauVar2 = (undefined1 (*) [32])0x0;
      }
      else {
        pauVar2 = (undefined1 (*) [32])FUN_140026798(uVar1);
      }
    }
    else {
      pauVar2 = (undefined1 (*) [32])FUN_140001794(uVar1);
    }
    *param_1 = pauVar2;
    param_1[1] = pauVar2;
    param_1[2] = *pauVar2 + uVar1;
    FUN_140028d10(pauVar2,0,uVar1);
    local_res8 = 0;
    param_1[1] = *pauVar2 + uVar1;
    FUN_1400175e8(&local_res8);
  }
  return;
}

