// FUN_14003dc88 @ 14003dc88

void FUN_14003dc88(undefined8 *param_1,longlong param_2,longlong param_3)

{
  ulong uVar1;
  
  uVar1 = FUN_140049c3c((short *)(param_1[2] + 600),0x55,param_2,param_3);
  if (uVar1 == 0) {
    uVar1 = FUN_140049c3c((short *)*param_1,param_1[1],param_2,param_3);
    if (uVar1 == 0) {
      *(undefined1 *)(param_1 + 3) = 1;
      return;
    }
  }
                    /* WARNING: Subroutine does not return */
  _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
}

