// FUN_140008008 @ 140008008

void FUN_140008008(undefined1 (*param_1) [32],byte param_2,ulonglong param_3)

{
  ulonglong uVar1;
  undefined1 (*pauVar2) [32];
  ulonglong uVar3;
  
  if (0x7fffffffffffffff < param_3) {
                    /* WARNING: Subroutine does not return */
    FUN_140004dbc();
  }
  *(undefined8 *)(*param_1 + 0x18) = 0xf;
  if (param_3 < 0x10) {
    *(ulonglong *)(*param_1 + 0x10) = param_3;
    FUN_140028d10(param_1,param_2,param_3);
    (*param_1)[param_3] = 0;
    return;
  }
  uVar1 = param_3 | 0xf;
  if (uVar1 < 0x8000000000000000) {
    if (uVar1 < 0x16) {
      uVar1 = 0x16;
    }
    uVar3 = uVar1 + 1;
    if (uVar3 < 0x1000) {
      if (uVar3 == 0) {
        pauVar2 = (undefined1 (*) [32])0x0;
      }
      else {
        pauVar2 = (undefined1 (*) [32])FUN_140026798(uVar3);
      }
      goto LAB_1400080a9;
    }
  }
  else {
    uVar3 = 0x8000000000000000;
    uVar1 = 0x7fffffffffffffff;
  }
  pauVar2 = (undefined1 (*) [32])FUN_140001794(uVar3);
LAB_1400080a9:
  *(undefined1 (**) [32])*param_1 = pauVar2;
  *(ulonglong *)(*param_1 + 0x10) = param_3;
  *(ulonglong *)(*param_1 + 0x18) = uVar1;
  FUN_140028d10(pauVar2,param_2,param_3);
  (*pauVar2)[param_3] = 0;
  return;
}

