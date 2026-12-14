// FUN_14003aa30 @ 14003aa30

char * FUN_14003aa30(int param_1)

{
  char *pcVar1;
  ulong uVar2;
  __acrt_ptd *p_Var3;
  LPVOID pvVar4;
  undefined *puVar5;
  
  p_Var3 = FUN_1400401cc();
  if (p_Var3 != (__acrt_ptd *)0x0) {
    if (*(longlong *)(p_Var3 + 0x78) == 0) {
      pvVar4 = _calloc_base(0x86,1);
      *(LPVOID *)(p_Var3 + 0x78) = pvVar4;
      FUN_1400403b4((LPVOID)0x0);
    }
    pcVar1 = *(char **)(p_Var3 + 0x78);
    if (pcVar1 != (char *)0x0) {
      puVar5 = FUN_14003a934((longlong)param_1);
      uVar2 = FUN_1400463c0(pcVar1,0x86,(longlong)puVar5,0x85);
      if (uVar2 == 0) {
        return *(char **)(p_Var3 + 0x78);
      }
                    /* WARNING: Subroutine does not return */
      _invoke_watson((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0);
    }
  }
  return "Visual C++ CRT: Not enough memory to complete call to strerror.";
}

