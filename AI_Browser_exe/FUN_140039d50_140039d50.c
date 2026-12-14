// FUN_140039d50 @ 140039d50

void FUN_140039d50(longlong *param_1)

{
  longlong lVar1;
  
  lVar1 = FUN_14002cc44(param_1);
  param_1[3] = *(longlong *)(lVar1 + 0x90);
  param_1[4] = *(longlong *)(lVar1 + 0x88);
  FUN_1400415c0(lVar1,param_1 + 3,param_1[1]);
  FUN_14004162c(lVar1,param_1 + 4,param_1[1]);
  if ((*(uint *)(lVar1 + 0x3a8) & 2) == 0) {
    *(uint *)(lVar1 + 0x3a8) = *(uint *)(lVar1 + 0x3a8) | 2;
    *(undefined1 *)(param_1 + 5) = 2;
  }
  return;
}

