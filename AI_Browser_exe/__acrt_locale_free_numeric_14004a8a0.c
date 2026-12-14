// __acrt_locale_free_numeric @ 14004a8a0

/* Library Function - Single Match
    __acrt_locale_free_numeric
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

void __acrt_locale_free_numeric(undefined8 *param_1)

{
  if (param_1 != (undefined8 *)0x0) {
    if ((undefined *)*param_1 != PTR_DAT_1400714c0) {
      FUN_1400403b4((undefined *)*param_1);
    }
    if ((undefined *)param_1[1] != PTR_DAT_1400714c8) {
      FUN_1400403b4((undefined *)param_1[1]);
    }
    if ((undefined *)param_1[2] != PTR_DAT_1400714d0) {
      FUN_1400403b4((undefined *)param_1[2]);
    }
    if ((undefined *)param_1[0xb] != PTR_DAT_140071518) {
      FUN_1400403b4((undefined *)param_1[0xb]);
    }
    if ((undefined *)param_1[0xc] != PTR_DAT_140071520) {
      FUN_1400403b4((undefined *)param_1[0xc]);
    }
  }
  return;
}

