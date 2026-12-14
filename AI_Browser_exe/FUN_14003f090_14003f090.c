// FUN_14003f090 @ 14003f090

ulonglong FUN_14003f090(short *param_1,longlong *param_2)

{
  ulong uVar1;
  ulonglong in_RAX;
  undefined4 extraout_var;
  
  if ((int)param_2[2] == 0) {
    in_RAX = param_2[1] - 2;
    if ((in_RAX < 2) && (in_RAX = FUN_14003f2a0(*param_2,param_2[1]), (char)in_RAX != '\0')) {
      uVar1 = FUN_140049c3c(param_1,0x40,*param_2,param_2[1]);
      if (uVar1 == 0) {
        uVar1 = FUN_140049c3c(param_1 + 0x90,0x55,*param_2,param_2[1]);
        if (uVar1 == 0) {
          return CONCAT71((int7)(CONCAT44(extraout_var,uVar1) >> 8),1);
        }
      }
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
  }
  return in_RAX & 0xffffffffffffff00;
}

