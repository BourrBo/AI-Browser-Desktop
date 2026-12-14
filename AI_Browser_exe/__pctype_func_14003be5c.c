// __pctype_func @ 14003be5c

/* Library Function - Single Match
    __pctype_func
   
   Library: Visual Studio 2019 Release */

ushort * __cdecl __pctype_func(void)

{
  __acrt_ptd *p_Var1;
  undefined8 *local_res8 [4];
  
  p_Var1 = FUN_140040054();
  local_res8[0] = *(undefined8 **)(p_Var1 + 0x90);
  __acrt_update_locale_info((longlong)p_Var1,(longlong *)local_res8);
  return (ushort *)*local_res8[0];
}

