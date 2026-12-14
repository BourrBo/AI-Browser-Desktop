// FUN_140052c92 @ 140052c92

void FUN_140052c92(undefined8 param_1,longlong param_2)

{
  undefined8 *puVar1;
  
  puVar1 = *(undefined8 **)(param_2 + 0x20);
  FUN_140002b64(*(undefined8 **)(param_2 + 0xa8),(undefined8 *)*puVar1,
                *(undefined8 **)(param_2 + 0x98));
  FUN_140001ef0(*(longlong **)(param_2 + 0xa8),(longlong *)*puVar1);
  *puVar1 = *(undefined8 *)(param_2 + 0x30);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException((void *)0x0,(ThrowInfo *)0x0);
}

