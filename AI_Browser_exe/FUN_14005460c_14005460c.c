// FUN_14005460c @ 14005460c

void FUN_14005460c(_EXCEPTION_POINTERS *param_1,longlong param_2)

{
  *(_EXCEPTION_POINTERS **)(param_2 + 0x80) = param_1;
  ExFilterRethrowFH4(param_1,*(EHExceptionRecord **)(param_2 + 0xf8),*(int *)(param_2 + 0xe8),
                     (int *)(param_2 + 0x20));
  return;
}

