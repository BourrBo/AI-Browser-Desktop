// FUN_1400074f0 @ 1400074f0

char * FUN_1400074f0(longlong param_1)

{
  char *pcVar1;
  
  pcVar1 = "Unknown exception";
  if (*(longlong *)(param_1 + 0x10) != 0) {
    pcVar1 = *(char **)(param_1 + 0x10);
  }
  return pcVar1;
}

