// FUN_14001244c @ 14001244c

int FUN_14001244c(longlong *param_1)

{
  int iVar1;
  
  if ((param_1[0x10] != 0) &&
     (iVar1 = (**(code **)(*param_1 + 0x18))(param_1,0xffffffff), iVar1 != -1)) {
    iVar1 = fflush((FILE *)param_1[0x10]);
    return (-1 < iVar1) - 1;
  }
  return 0;
}

