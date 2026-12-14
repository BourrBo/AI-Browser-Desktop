// FUN_1400437ac @ 1400437ac

LARGE_INTEGER FUN_1400437ac(FILE *param_1,longlong *param_2)

{
  LARGE_INTEGER LVar1;
  
  if (param_1 == (FILE *)0x0) {
    *(undefined1 *)(param_2 + 6) = 1;
    *(undefined4 *)((longlong)param_2 + 0x2c) = 0x16;
    FUN_14002cf64((wchar_t *)0x0,(wchar_t *)0x0,(wchar_t *)0x0,0,0,param_2);
    LVar1.QuadPart = -1;
  }
  else {
    FUN_1400339e4((longlong)param_1);
    LVar1 = FUN_140043818(param_1,param_2);
    FUN_1400339f0((longlong)param_1);
  }
  return (LARGE_INTEGER)LVar1.QuadPart;
}

