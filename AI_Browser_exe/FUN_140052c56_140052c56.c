// FUN_140052c56 @ 140052c56

void FUN_140052c56(undefined8 param_1,longlong param_2)

{
  undefined8 *puVar1;
  
  puVar1 = *(undefined8 **)(param_2 + 0x20);
  FUN_140001ef0(*(longlong **)(param_2 + 0xa8),(longlong *)*puVar1);
  *puVar1 = *(undefined8 *)(param_2 + 0x98);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException((void *)0x0,(ThrowInfo *)0x0);
}

