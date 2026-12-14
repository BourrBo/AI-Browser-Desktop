// FUN_140017cb0 @ 140017cb0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

DWORD FUN_140017cb0(char *param_1)

{
  undefined8 *****hHandle;
  DWORD DVar1;
  HANDLE hThread;
  bool bVar2;
  DWORD DVar3;
  BOOL BVar4;
  undefined8 ******ppppppuVar5;
  int *piVar6;
  undefined *puVar7;
  HMODULE pHVar8;
  undefined8 *puVar9;
  undefined1 auStackY_1d8 [32];
  DWORD local_1a8 [2];
  HANDLE local_1a0;
  undefined8 *****local_198;
  HINSTANCE__ local_190 [6];
  HINSTANCE__ local_178 [6];
  undefined8 *****local_160;
  longlong local_158 [17];
  undefined **local_d0 [13];
  undefined8 local_68 [8];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStackY_1d8;
  local_1a0 = (HANDLE)0x0;
  ppppppuVar5 = FUN_1400180f0(param_1,&local_198,(longlong *)&local_1a0);
  hHandle = *ppppppuVar5;
  *ppppppuVar5 = (undefined8 *****)0x0;
  local_160 = hHandle;
  if (local_198 != (undefined8 *****)0x0) {
    CloseHandle(local_198);
  }
  hThread = local_1a0;
  if (param_1[2] != '\0') {
    piVar6 = (int *)FUN_14001c8bc();
    bVar2 = FUN_14001c930(piVar6,0);
    if (bVar2) {
      FUN_140002e14(local_158,1);
      FUN_1400012f0(local_158,"ResumeThread()");
      puVar7 = FUN_14001c8bc();
      FUN_140006fb4((longlong)puVar7,0,
                    (undefined1 (*) [32])
                    L"s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",0x43,
                    (undefined1 (*) [32])L"Executor::execAndWaitForExit",(longlong)local_158);
      FUN_140003a14((longlong)local_d0);
      local_d0[0] = std::ios_base::vftable;
      std::ios_base::_Ios_base_dtor((ios_base *)local_d0);
    }
    DVar3 = ResumeThread(hThread);
    if (DVar3 == 0xffffffff) {
      FUN_14001746c(local_158,"ResumeThread() failed");
      DVar3 = GetLastError();
      pHVar8 = FUN_14001e7d8(local_190,(longlong)local_158,(LPCWSTR)ResumeThread_exref,DVar3,
                             "System error");
      puVar9 = FUN_1400032c0((undefined8 *)local_178,
                             "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",
                             "Executor::execAndWaitForExit",0x45);
      FUN_1400171f0(local_68,(longlong *)pHVar8,puVar9);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f5a8);
    }
  }
  DVar3 = WaitForSingleObject(hHandle,0xffffffff);
  if (DVar3 == 0xffffffff) {
    FUN_14001746c(local_158,"WaitForSingleObject() failed");
    DVar3 = GetLastError();
    pHVar8 = FUN_14001e7d8(local_178,(longlong)local_158,(LPCWSTR)WaitForSingleObject_exref,DVar3,
                           "System error");
    puVar9 = FUN_1400032c0((undefined8 *)local_190,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",
                           "Executor::execAndWaitForExit",0x4b);
    FUN_1400171f0(local_68,(longlong *)pHVar8,puVar9);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f5a8);
  }
  local_1a8[0] = 0;
  BVar4 = GetExitCodeProcess(hHandle,local_1a8);
  if (BVar4 != 0) {
    DVar3 = GetProcessId(hHandle);
    if (DVar3 != 0) {
      piVar6 = (int *)FUN_14001c8bc();
      bVar2 = FUN_14001c930(piVar6,0);
      if (bVar2) {
        FUN_140002e14(local_158,1);
        DVar1 = local_1a8[0];
        FUN_1400012f0(local_158,"Process with PID=");
        FUN_1400176c4(local_158,DVar3);
        FUN_1400012f0(local_158," terminated. Exit code=");
        FUN_1400176c4(local_158,DVar1);
        puVar7 = FUN_14001c8bc();
        FUN_140006fb4((longlong)puVar7,0,
                      (undefined1 (*) [32])
                      L"s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",0x5a,
                      (undefined1 (*) [32])L"Executor::execAndWaitForExit",(longlong)local_158);
        FUN_140003a14((longlong)local_d0);
        local_d0[0] = std::ios_base::vftable;
        std::ios_base::_Ios_base_dtor((ios_base *)local_d0);
      }
      DVar3 = local_1a8[0];
      if (hHandle != (undefined8 *****)0x0) {
        CloseHandle(hHandle);
      }
      if (hThread != (HANDLE)0x0) {
        CloseHandle(hThread);
      }
      return DVar3;
    }
    FUN_14001746c(local_158,"GetProcessId() failed.");
    DVar3 = GetLastError();
    pHVar8 = FUN_14001e7d8(local_178,(longlong)local_158,(LPCWSTR)GetProcessId_exref,DVar3,
                           "System error");
    puVar9 = FUN_1400032c0((undefined8 *)local_190,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",
                           "Executor::execAndWaitForExit",0x56);
    FUN_1400171f0(local_68,(longlong *)pHVar8,puVar9);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f5a8);
  }
  FUN_14001746c(local_158,"GetExitCodeProcess() failed");
  DVar3 = GetLastError();
  pHVar8 = FUN_14001e7d8(local_178,(longlong)local_158,(LPCWSTR)GetExitCodeProcess_exref,DVar3,
                         "System error");
  puVar9 = FUN_1400032c0((undefined8 *)local_190,
                         "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",
                         "Executor::execAndWaitForExit",0x51);
  FUN_1400171f0(local_68,(longlong *)pHVar8,puVar9);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f5a8);
}

