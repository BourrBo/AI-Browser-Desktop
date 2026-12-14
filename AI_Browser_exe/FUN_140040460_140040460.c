// FUN_140040460 @ 140040460

ulonglong FUN_140040460(undefined8 param_1,undefined8 param_2,ulonglong param_3,int param_4)

{
  int iVar1;
  ulonglong uVar2;
  uint uVar3;
  uint uVar4;
  
  if (param_4 == 2) {
    iVar1 = 2;
    uVar4 = 0x22;
    uVar3 = 4;
  }
  else {
    if (((param_4 == 3) || (param_4 == 4)) || (param_4 == 5)) {
      uVar2 = _handle_nan(param_3);
      return uVar2;
    }
    if (param_4 == 6) {
      iVar1 = 1;
      uVar4 = 0x21;
      uVar3 = 8;
    }
    else if ((param_4 == 7) || (param_4 == 8)) {
      iVar1 = 4;
      uVar4 = 0x22;
      uVar3 = 0x12;
    }
    else {
      if (param_4 != 9) {
        return param_3;
      }
      iVar1 = 3;
      uVar4 = 0x22;
      uVar3 = 0x11;
    }
  }
  FUN_14004cc10(&DAT_14005f958,0x1d,param_3,iVar1,uVar3,uVar4,param_1,param_2,2);
  return param_3;
}

