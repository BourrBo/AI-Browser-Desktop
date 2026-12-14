// FUN_140041c9c @ 140041c9c

void FUN_140041c9c(ushort *param_1)

{
  LCID Locale;
  FARPROC pFVar1;
  
  pFVar1 = FUN_14004172c(0x10,"IsValidLocaleName",(uint *)&DAT_140060c40,(uint *)"IsValidLocaleName"
                        );
  if (pFVar1 != (FARPROC)0x0) {
    (*(code *)PTR__guard_dispatch_icall_1400553c8)(param_1);
    return;
  }
  Locale = FUN_140041e70(param_1,0);
                    /* WARNING: Could not recover jumptable at 0x000140041cf8. Too many branches */
                    /* WARNING: Treating indirect jump as call */
  IsValidLocale(Locale,1);
  return;
}

