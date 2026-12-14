// __doserrno @ 14002fea4

/* Library Function - Single Match
    __doserrno
   
   Libraries: Visual Studio 2017 Release, Visual Studio 2019 Release */

ulong * __cdecl __doserrno(void)

{
  __acrt_ptd *p_Var1;
  
  p_Var1 = FUN_1400401cc();
  if (p_Var1 == (__acrt_ptd *)0x0) {
    p_Var1 = (__acrt_ptd *)&DAT_1400713a0;
  }
  else {
    p_Var1 = p_Var1 + 0x20;
  }
  return (ulong *)p_Var1;
}

