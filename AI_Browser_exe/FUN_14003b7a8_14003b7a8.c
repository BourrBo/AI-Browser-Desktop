// FUN_14003b7a8 @ 14003b7a8

void FUN_14003b7a8(UINT param_1)

{
  bool bVar1;
  HANDLE hProcess;
  
  bVar1 = FUN_14003b7dc();
  if (bVar1) {
    hProcess = GetCurrentProcess();
    TerminateProcess(hProcess,param_1);
  }
  FUN_14003b800(param_1);
                    /* WARNING: Subroutine does not return */
  ExitProcess(param_1);
}

