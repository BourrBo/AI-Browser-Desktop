// FUN_14002fe18 @ 14002fe18

void FUN_14002fe18(int param_1)

{
  undefined4 uVar1;
  __acrt_ptd *p_Var2;
  __acrt_ptd *p_Var3;
  
  p_Var2 = FUN_1400401cc();
  if (p_Var2 == (__acrt_ptd *)0x0) {
    p_Var2 = (__acrt_ptd *)&DAT_1400713a4;
  }
  else {
    p_Var2 = p_Var2 + 0x24;
  }
  *(int *)p_Var2 = param_1;
  uVar1 = __acrt_errno_from_os_error(param_1);
  p_Var3 = FUN_1400401cc();
  p_Var2 = (__acrt_ptd *)&DAT_1400713a0;
  if (p_Var3 != (__acrt_ptd *)0x0) {
    p_Var2 = p_Var3 + 0x20;
  }
  *(undefined4 *)p_Var2 = uVar1;
  return;
}

