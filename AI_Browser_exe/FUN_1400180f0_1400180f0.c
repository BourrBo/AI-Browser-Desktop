// FUN_1400180f0 @ 1400180f0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Type propagation algorithm not settling */

undefined8 ****** FUN_1400180f0(char *param_1,undefined8 ******param_2,longlong *param_3)

{
  HANDLE pvVar1;
  bool bVar2;
  BOOL BVar3;
  int *piVar4;
  undefined *puVar5;
  longlong *plVar6;
  HMODULE pHVar7;
  undefined8 *puVar8;
  undefined8 ***********pppppppppppuVar9;
  LPWSTR pWVar10;
  LPCWSTR pWVar11;
  DWORD DVar12;
  LPCWSTR lpApplicationName;
  undefined1 auStackY_3d8 [32];
  undefined2 local_388 [4];
  LPWSTR local_380;
  undefined8 *puStack_378;
  undefined8 *local_370;
  undefined8 ***********local_368;
  _PROCESS_INFORMATION local_360;
  longlong local_340;
  longlong local_338;
  HINSTANCE__ local_330 [6];
  HINSTANCE__ local_318 [8];
  longlong local_2f8 [17];
  undefined **local_270 [13];
  _STARTUPINFOW local_208;
  longlong local_198 [17];
  undefined **local_110 [12];
  undefined8 ***********local_b0 [2];
  ulonglong local_a0;
  ulonglong local_98;
  undefined8 local_88 [8];
  ulonglong local_48;
  
  local_48 = DAT_140071348 ^ (ulonglong)auStackY_3d8;
  local_368 = (undefined8 ***********)param_2;
  FUN_14001794c((longlong)param_1,(longlong *)local_b0);
  pppppppppppuVar9 = local_b0;
  if (7 < local_98) {
    pppppppppppuVar9 = local_b0[0];
  }
  local_340 = (longlong)pppppppppppuVar9 + local_a0 * 2;
  local_368 = local_b0;
  if (7 < local_98) {
    local_368 = local_b0[0];
  }
  local_380 = (LPWSTR)0x0;
  puStack_378 = (undefined8 *)0x0;
  local_370 = (undefined8 *)0x0;
  FUN_140016af4(&local_380,local_340 - (longlong)local_368 >> 1,&local_368,&local_340);
  local_388[0] = 0;
  if (puStack_378 == local_370) {
    FUN_140016be4((longlong *)&local_380,puStack_378,local_388);
  }
  else {
    *(undefined2 *)puStack_378 = 0;
    puStack_378 = (undefined8 *)((longlong)puStack_378 + 2);
  }
  FUN_140028d10((undefined1 (*) [32])&local_208,0,0x68);
  local_208.cb = 0x68;
  FUN_140028d10((undefined1 (*) [32])&local_360,0,0x18);
  DVar12 = -(uint)(param_1[2] != '\0') & 4;
  if (*param_1 == '\0') {
    local_208.dwFlags = local_208.dwFlags | 1;
    local_208.wShowWindow = 0;
    DVar12 = DVar12 | 0x8000000;
  }
  FUN_140002e14(local_2f8,1);
  FUN_1400012f0(local_2f8,"CreateProcess");
  if (param_1[2] != '\0') {
    FUN_1400012f0(local_2f8,"[suspended]");
  }
  if (*param_1 != '\0') {
    FUN_1400012f0(local_2f8,"[visible]");
  }
  if (param_1[1] != '\0') {
    FUN_1400012f0(local_2f8,"[inherit]");
  }
  FUN_1400012f0(local_2f8,"(");
  lpApplicationName = (LPCWSTR)(param_1 + 0x28);
  pWVar11 = lpApplicationName;
  if (7 < *(ulonglong *)(param_1 + 0x40)) {
    pWVar11 = *(LPCWSTR *)lpApplicationName;
  }
  FUN_14000230c(local_2f8,pWVar11,*(ulonglong *)(param_1 + 0x38));
  FUN_1400012f0(local_2f8,", ");
  pppppppppppuVar9 = local_b0;
  if (7 < local_98) {
    pppppppppppuVar9 = local_b0[0];
  }
  FUN_14000230c(local_2f8,pppppppppppuVar9,local_a0);
  FUN_1400012f0(local_2f8,")");
  if (7 < *(ulonglong *)(param_1 + 0x40)) {
    lpApplicationName = *(LPCWSTR *)lpApplicationName;
  }
  BVar3 = CreateProcessW(lpApplicationName,local_380,(LPSECURITY_ATTRIBUTES)0x0,
                         (LPSECURITY_ATTRIBUTES)0x0,(uint)(param_1[1] != '\0'),DVar12,(LPVOID)0x0,
                         (LPCWSTR)0x0,&local_208,&local_360);
  if (BVar3 == 0) {
    FUN_1400015f4(local_2f8," failed");
    DVar12 = GetLastError();
    pHVar7 = FUN_14001e7d8(local_330,(longlong)local_2f8,(LPCWSTR)CreateProcessW_exref,DVar12,
                           "System error");
    puVar8 = FUN_1400032c0((undefined8 *)local_318,
                           "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",
                           "Executor::startProcess",0x8d);
    FUN_1400171f0(local_88,(longlong *)pHVar7,puVar8);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_88,(ThrowInfo *)&DAT_14006f5a8);
  }
  FUN_1400012f0(local_2f8," succeeded; PID=");
  FUN_1400176c4(local_2f8,local_360.dwProcessId);
  piVar4 = (int *)FUN_14001c8bc();
  bVar2 = FUN_14001c930(piVar4,0);
  if (bVar2) {
    puVar5 = FUN_14001c8bc();
    FUN_140006fb4((longlong)puVar5,0,
                  (undefined1 (*) [32])
                  L"s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",0x91,
                  (undefined1 (*) [32])L"Executor::startProcess",(longlong)local_2f8);
  }
  if ((param_3 != (longlong *)0x0) && (param_3 != &local_338)) {
    pvVar1 = (HANDLE)*param_3;
    *param_3 = (longlong)local_360.hThread;
    local_360.hThread = pvVar1;
  }
  if (local_360.hThread != (HANDLE)0x0) {
    CloseHandle(local_360.hThread);
  }
  if (*(longlong *)(param_1 + 8) != 0) {
    piVar4 = (int *)FUN_14001c8bc();
    bVar2 = FUN_14001c930(piVar4,0);
    if (bVar2) {
      FUN_140002e14(local_198,1);
      FUN_1400012f0(local_198,"AssignProcessToJobObject(PID=");
      FUN_1400176c4(local_198,local_360.dwProcessId);
      FUN_1400012f0(local_198,")");
      puVar5 = FUN_14001c8bc();
      FUN_140006fb4((longlong)puVar5,0,
                    (undefined1 (*) [32])
                    L"s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",0x9c,
                    (undefined1 (*) [32])L"Executor::startProcess",(longlong)local_198);
      FUN_140003a14((longlong)local_110);
      local_110[0] = std::ios_base::vftable;
      std::ios_base::_Ios_base_dtor((ios_base *)local_110);
    }
    BVar3 = AssignProcessToJobObject(*(HANDLE *)(param_1 + 8),local_360.hProcess);
    if (BVar3 == 0) {
      plVar6 = FUN_1400034a4(local_198);
      DVar12 = GetLastError();
      plVar6 = FUN_1400015f4(plVar6,"AssignProcessToJobObject() failed");
      pHVar7 = FUN_14001e7d8(local_318,(longlong)plVar6,(LPCWSTR)AssignProcessToJobObject_exref,
                             DVar12,"System error");
      puVar8 = FUN_1400032c0((undefined8 *)local_330,
                             "s\\open\\src\\jdk.jpackage\\windows\\native\\common\\Executor.cpp",
                             "Executor::startProcess",0xa0);
      FUN_1400171f0(local_88,(longlong *)pHVar7,puVar8);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_88,(ThrowInfo *)&DAT_14006f5a8);
    }
  }
  *param_2 = local_360.hProcess;
  FUN_140003a14((longlong)local_270);
  local_270[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_270);
  if (local_380 != (LPWSTR)0x0) {
    pWVar10 = local_380;
    if ((0xfff < (ulonglong)(((longlong)local_370 - (longlong)local_380 >> 1) * 2)) &&
       (pWVar10 = *(LPWSTR *)(local_380 + -4),
       0x1f < (ulonglong)((longlong)local_380 + (-8 - (longlong)pWVar10)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pWVar10);
    local_380 = (LPWSTR)0x0;
    puStack_378 = (undefined8 *)0x0;
    local_370 = (undefined8 *)0x0;
  }
  FID_conflict__Tidy_deallocate((longlong *)local_b0);
  return param_2;
}

